package ao.gov.minfin.agt.auditoria.api_auditoria.service;

import ao.gov.minfin.agt.auditoria.api_auditoria.dto.FuncionarioDTO;
import ao.gov.minfin.agt.auditoria.api_auditoria.model.Funcionario;

public interface FuncionarioService {
	Funcionario salvar(FuncionarioDTO funcionarioDTO);
}
