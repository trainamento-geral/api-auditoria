package ao.gov.minfin.agt.auditoria.api_auditoria.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import ao.gov.minfin.agt.auditoria.api_auditoria.model.Departamento;

public interface DepartamentoRepository extends JpaRepository<Departamento, String>{

	@Query(value = "SELECT * FROM DB_SAFT.TB_DEPARTAMENTO D WHERE D.CODIGO=?1",nativeQuery = true)
	Departamento BUSCAR_DEPARTAMENTO_POR_CODIGO(String codigo);

	@Query(value = "SELECT * FROM DB_SAFT.TB_DEPARTAMENTO D",nativeQuery = true)
	List<Departamento> BUSCAR_DEPARAMENTO_TODOS();
}
