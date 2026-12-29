package ao.gov.minfin.agt.auditoria.test;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.data.jpa.repository.JpaRepository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.support.TransactionTemplate;

import ao.gov.minfin.agt.auditoria.starter.model.TipoEventoEnum;
import ao.gov.minfin.agt.auditoria.starter.repository.HistoricoRepository;

@AutoConfigureMockMvc
@SpringBootTest(properties = {
    "auditoria.web.enabled=true",
    "spring.datasource.url=jdbc:h2:mem:auditoria;MODE=Oracle",
    "spring.datasource.driver-class-name=org.h2.Driver",
    "spring.datasource.username=sa",
    "spring.datasource.password=",
    "spring.jpa.database-platform=org.hibernate.dialect.H2Dialect",
    "spring.jpa.hibernate.ddl-auto=create-drop",
    "spring.jpa.show-sql=false"
})
class AuditoriaIntegrationTests {
    @Autowired RegistoTesteRepository registos;
    @Autowired HistoricoRepository historicos;
    @Autowired TransactionTemplate transacao;
    @Autowired JdbcTemplate jdbc;
    @Autowired MockMvc api;
    @Autowired GrupoTesteRepository grupos;

    @Test
    void consultaHistoricoAposEliminacaoSemMisturarEntidades() throws Exception {
        grupos.save(new GrupoTeste("C1"));
        RegistoTeste registo = new RegistoTeste("C1");
        registo.setDesignacao("Inicial");
        registos.save(registo);
        registo.setDesignacao("Final");
        registos.save(registo);
        registos.deleteById("C1");

        String url = "/v1/historico?entidade=RegistoTeste&registroId=C1&tamanho=1";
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
        api.perform(get("/v1/historico?entidade=GrupoTeste&registroId=C1"))
                .andExpect(jsonPath("$.totalEventos").value(1));
    }

    @Test
    void gravaOperacoesEDetalhesAposCommit() {
        RegistoTeste registo = new RegistoTeste("F1");
        registo.setDesignacao("A");
        registos.save(registo);
        registo.setDesignacao("B");
        registos.save(registo);
        registos.deleteById("F1");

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
            registos.saveAndFlush(new RegistoTeste("F2"));
            assertThat(historicos.findAll()).extracting("registroId").contains("F2");
            status.setRollbackOnly();
        });
        assertThat(historicos.findAll()).extracting("registroId").doesNotContain("F2");
        assertThat(jdbc.queryForObject("select count(*) from tb_historico_detalhe", Long.class)).isEqualTo(antes);
    }
}

@SpringBootConfiguration
@EnableAutoConfiguration
class ContextoTeste {}

@Entity
class RegistoTeste {
    @Id String id;
    String designacao;

    protected RegistoTeste() {}
    RegistoTeste(String id) { this.id = id; }
    void setDesignacao(String designacao) { this.designacao = designacao; }
}

@Entity
class GrupoTeste {
    @Id String id;

    protected GrupoTeste() {}
    GrupoTeste(String id) { this.id = id; }
}

interface RegistoTesteRepository extends JpaRepository<RegistoTeste, String> {}
interface GrupoTesteRepository extends JpaRepository<GrupoTeste, String> {}