package ao.gov.minfin.agt.auditoria.api_auditoria.dto;

import java.time.LocalDate;

import ao.gov.minfin.agt.auditoria.api_auditoria.model.Sexo;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FuncionarioDTO {
	private String nif;
	private String nome;
	private String email;
	private String telefone;
	private LocalDate dataCadastro;
	@Enumerated(EnumType.STRING)
	private Sexo sexo;
	private String deparamento;
	private String funcao;
}