package ao.gov.minfin.agt.auditoria.api_auditoria.service.impl;


import org.springframework.stereotype.Service;

import ao.gov.minfin.agt.auditoria.api_auditoria.dto.FuncionarioDTO;
import ao.gov.minfin.agt.auditoria.api_auditoria.model.Funcionario;
import ao.gov.minfin.agt.auditoria.api_auditoria.repository.FuncionarioRepository;
import ao.gov.minfin.agt.auditoria.api_auditoria.service.FuncionarioService;

@Service
public class FuncionarioServiceImpl implements FuncionarioService{
	private final  FuncionarioRepository funcionarioRepository;

	FuncionarioServiceImpl(FuncionarioRepository funcionarioRepository) {
		this.funcionarioRepository = funcionarioRepository;
	}
	
	@Override
	public Funcionario salvar(FuncionarioDTO funcionarioDTO) {
		Funcionario funcionario = new Funcionario(funcionarioDTO);
		
		Funcionario save = this.funcionarioRepository.save(funcionario);
		return save;
	}
}
