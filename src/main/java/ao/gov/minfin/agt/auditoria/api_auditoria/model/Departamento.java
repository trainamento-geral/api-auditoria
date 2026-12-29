package ao.gov.minfin.agt.auditoria.api_auditoria.model;

import ao.gov.minfin.agt.auditoria.api_auditoria.dto.DepartamentoDTO;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="TB_DEPARTAMENTO")
public class Departamento {
	@Id
	@Column(name = "CODIGO")
	private String codigo;
	@Column(name = "DESIGNACAO")
	private String designacao;
	@Column(name = "ACTIVO")
	private boolean activo;
	
	public Departamento() {}
	
	public Departamento(String departamento) {
		setCodigo(departamento);
	}
	public Departamento(DepartamentoDTO departamentoDTO) {
		setCodigo(departamentoDTO.getCodigo());
		setDesignacao(departamentoDTO.getDesignacao());
		setActivo(departamentoDTO.isActivo());
	}
}
