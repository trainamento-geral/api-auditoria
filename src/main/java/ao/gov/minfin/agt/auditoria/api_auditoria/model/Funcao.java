package ao.gov.minfin.agt.auditoria.api_auditoria.model;

import ao.gov.minfin.agt.auditoria.api_auditoria.dto.FuncaoDTO;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="TB_FUNCAO")
public class Funcao {
	@Id
	@Column(name="CODIGO",length = 20)
	private String codigo; 
	
	@Column(name="DESIGNACAO",length = 80)
	private String designacao;
	
	@Column(name="ACTIVO")
	private boolean activo;
	
	public Funcao() {}
	
	public Funcao(String funcao) {
		setCodigo(funcao);
	}
	
	public Funcao(FuncaoDTO funcaoDTO) {
	   setCodigo(funcaoDTO.getCodigo());
	   setDesignacao(funcaoDTO.getDesignacao());
	   setActivo(funcaoDTO.isActivo());
	}
}
