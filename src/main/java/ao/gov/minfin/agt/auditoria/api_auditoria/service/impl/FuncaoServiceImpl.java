package ao.gov.minfin.agt.auditoria.api_auditoria.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import ao.gov.minfin.agt.auditoria.api_auditoria.dto.FuncaoDTO;
import ao.gov.minfin.agt.auditoria.api_auditoria.model.Funcao;
import ao.gov.minfin.agt.auditoria.api_auditoria.repository.FuncaoRepository;
import ao.gov.minfin.agt.auditoria.api_auditoria.service.FuncaoService;

@Service
public class FuncaoServiceImpl implements FuncaoService{
	private final  FuncaoRepository funcaoRepository;


	FuncaoServiceImpl(FuncaoRepository funcaoRepository) {
		this.funcaoRepository = funcaoRepository;
	}
	
	@Override
	public Funcao salvar(FuncaoDTO FuncaoDTO) {
		Funcao funcao = new Funcao(FuncaoDTO);
		return  this.funcaoRepository.save(funcao);
	}

	@Override
	public Funcao buscarPorCodigo(String codigo) {
		return this.funcaoRepository.BUSCAR_FUNCAO_POR_CODIGO(codigo);
	}

	@Override
	public List<Funcao> listar() {
		return this.funcaoRepository.BUSCAR_FUNCAO_TODOS();
	}
}
