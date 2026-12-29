package ao.gov.minfin.agt.auditoria.api_auditoria.dto;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class DepartamentoDTO {
	private String codigo;
	private String designacao;
	private boolean activo;
}
