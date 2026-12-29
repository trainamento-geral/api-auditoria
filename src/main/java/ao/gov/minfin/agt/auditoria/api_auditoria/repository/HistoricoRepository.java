package ao.gov.minfin.agt.auditoria.api_auditoria.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import ao.gov.minfin.agt.auditoria.api_auditoria.model.Historico;


public interface HistoricoRepository extends JpaRepository<Historico, Long> {
    Page<Historico> findByTabelaAndRegistroIdOrderByDataEventoDescIdDesc(
            String tabela, String registroId, Pageable pagina);
}
