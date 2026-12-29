package ao.gov.minfin.agt.auditoria.api_auditoria;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import ao.gov.minfin.agt.auditoria.api_auditoria.model.Departamento;
import ao.gov.minfin.agt.auditoria.api_auditoria.repository.DepartamentoRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.support.TransactionTemplate;

import ao.gov.minfin.agt.auditoria.api_auditoria.model.Funcao;
import ao.gov.minfin.agt.auditoria.api_auditoria.model.TipoEventoEnum;
import ao.gov.minfin.agt.auditoria.api_auditoria.repository.FuncaoRepository;
import ao.gov.minfin.agt.auditoria.api_auditoria.repository.HistoricoRepository;

@AutoConfigureMockMvc
@SpringBootTest(properties = {
    "spring.datasource.url=jdbc:h2:mem:auditoria;MODE=Oracle",
    "spring.datasource.driver-class-name=org.h2.Driver",
    "spring.datasource.username=sa",
    "spring.datasource.password=",
    "spring.jpa.database-platform=org.hibernate.dialect.H2Dialect",
    "spring.jpa.hibernate.ddl-auto=create-drop",
    "spring.jpa.show-sql=false"
})
class ApiAuditoriaApplicationTests {
    @Autowired FuncaoRepository funcoes;
    @Autowired HistoricoRepository historicos;
    @Autowired TransactionTemplate transacao;
    @Autowired JdbcTemplate jdbc;
    @Autowired MockMvc api;
    @Autowired DepartamentoRepository departamentos;

    @Test
    void consultaHistoricoAposEliminacaoSemMisturarEntidades() throws Exception {
        departamentos.save(new Departamento("C1"));
        Funcao funcao = new Funcao("C1");
        funcao.setDesignacao("Inicial");
        funcoes.save(funcao);
        funcao.setDesignacao("Final");
        funcoes.save(funcao);
        funcoes.deleteById("C1");

        String url = "/v1/historico?entidade=Funcao&registroId=C1&tamanho=1";
        api.perform(get(url + "&pagina=-1"))
                .andExpect(status().isBadRequest());
        api.perform(get(url))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalEventos").value(3))
                .andExpect(jsonPath("$.eventos.length()").value(1))
                .andExpect(jsonPath("$.eventos[0].operacao").value("DELETE"));
        api.perform(get(url + "&pagina=1"))
                .andExpect(jsonPath("$.eventos[0].operacao").value("UPDATE"))
                .andExpect(jsonPath("$.eventos[0].detalhes[0].campo").value("designacao"))
                .andExpect(jsonPath("$.eventos[0].detalhes[0].valorAntigo").value("Inicial"))
                .andExpect(jsonPath("$.eventos[0].detalhes[0].valorNovo").value("Final"));
        api.perform(get("/v1/historico?entidade=Departamento&registroId=C1"))
                .andExpect(jsonPath("$.totalEventos").value(1));
    }

    @Test
    void gravaOperacoesEDetalhesAposCommit() {
        Funcao funcao = new Funcao("F1");
        funcao.setDesignacao("A");
        funcoes.save(funcao);
        funcao.setDesignacao("B");
        funcoes.save(funcao);
        funcoes.deleteById("F1");

        assertThat(historicos.findAll()).filteredOn("registroId", "F1")
            .extracting("tipoEvento").containsExactlyInAnyOrder(
                TipoEventoEnum.INSERT, TipoEventoEnum.UPDATE, TipoEventoEnum.DELETE);
        assertThat(jdbc.query("""
            select d.valor_antigo, d.valor_novo from tb_historico_detalhe d
            join tb_historico h on h.id = d.historico_id
            where h.registro_id = 'F1' and d.campo = 'designacao' order by h.id
            """, (rs, i) -> rs.getString(1) + "->" + rs.getString(2)))
            .containsExactly("null->A", "A->B", "B->null");
    }

    @Test
    void rollbackDesfazHistoricoEDetalhes() {
        long antes = jdbc.queryForObject("select count(*) from tb_historico_detalhe", Long.class);
        transacao.executeWithoutResult(status -> {
            funcoes.saveAndFlush(new Funcao("F2"));
            assertThat(historicos.findAll()).extracting("registroId").contains("F2");
            status.setRollbackOnly();
        });
        assertThat(historicos.findAll()).extracting("registroId").doesNotContain("F2");
        assertThat(jdbc.queryForObject("select count(*) from tb_historico_detalhe", Long.class)).isEqualTo(antes);
    }
}
