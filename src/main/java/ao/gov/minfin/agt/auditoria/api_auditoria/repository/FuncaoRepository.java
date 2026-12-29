package ao.gov.minfin.agt.auditoria.api_auditoria.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import ao.gov.minfin.agt.auditoria.api_auditoria.model.Funcao;

public interface FuncaoRepository extends JpaRepository<Funcao, String>{

	@Query(value = "SELECT * FROM DB_SAFT.TB_FUNCAO F WHERE F.CODIGO=?1",nativeQuery = true)
	Funcao BUSCAR_FUNCAO_POR_CODIGO(String codigo);

	@Query(value = "SELECT * FROM DB_SAFT.TB_FUNCAO F",nativeQuery = true)
	List<Funcao> BUSCAR_FUNCAO_TODOS();

}
