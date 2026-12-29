package ao.gov.minfin.agt.auditoria.starter.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import ao.gov.minfin.agt.auditoria.starter.model.HistoricoDetalhes;


public interface HistoricoDetalheRepository extends JpaRepository<HistoricoDetalhes, Long>{
    List<HistoricoDetalhes> findByHistorico_IdInOrderByIdAsc(List<Long> ids);
}
