package ao.gov.minfin.agt.auditoria.api_auditoria.model;

import java.time.LocalDate;

import ao.gov.minfin.agt.auditoria.api_auditoria.dto.FuncionarioDTO;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="TB_FUNCIONARIO")
public class Funcionario {
	@Id
	@Column(name="NIF")
	private String nif;
	
	@Column(name = "NOME",length = 200)
	private String nome;
	
	@Column(name = "EMAIL",length = 80)
	private String email;
	
	@Column(name = "TELEFONE",length = 20)
	private String telefone;
	
	@Column(name = "DATA_CADASTRO")
	private LocalDate dataCadastro;
	
	@Enumerated(EnumType.STRING)
	@Column(name="SEXO")
	private Sexo sexo;
	
	@ManyToOne
	@JoinColumn(name="DEPARAMENTO_ID")
	private Departamento deparamento;

	@ManyToOne
	@JoinColumn(name="FUNCAO_ID")
	private Funcao funcao;

	public Funcionario() {}
	public Funcionario(FuncionarioDTO funcionarioDTO) {
	   setNif(funcionarioDTO.getNif());
	   setNome(funcionarioDTO.getNome());
	   setEmail(funcionarioDTO.getEmail());
	   setTelefone(funcionarioDTO.getTelefone());
	   setDataCadastro(LocalDate.now());
	   setSexo(funcionarioDTO.getSexo());
	   setDeparamento(new Departamento(funcionarioDTO.getDeparamento()));	
	   setFuncao(new Funcao(funcionarioDTO.getFuncao()));
    }
}
