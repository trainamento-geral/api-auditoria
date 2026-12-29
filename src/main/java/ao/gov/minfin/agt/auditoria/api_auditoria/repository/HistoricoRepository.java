package ao.gov.minfin.agt.auditoria.api_auditoria.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ao.gov.minfin.agt.auditoria.api_auditoria.model.Historico;


public interface HistoricoRepository extends JpaRepository<Historico, Long> {
}
