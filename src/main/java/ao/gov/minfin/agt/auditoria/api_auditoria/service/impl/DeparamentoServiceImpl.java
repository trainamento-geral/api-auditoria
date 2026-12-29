package ao.gov.minfin.agt.auditoria.api_auditoria.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import ao.gov.minfin.agt.auditoria.api_auditoria.dto.DepartamentoDTO;
import ao.gov.minfin.agt.auditoria.api_auditoria.model.Departamento;
import ao.gov.minfin.agt.auditoria.api_auditoria.repository.DepartamentoRepository;
import ao.gov.minfin.agt.auditoria.api_auditoria.service.DepartamentoService;

@Service
public class DeparamentoServiceImpl implements DepartamentoService{
	private final  DepartamentoRepository departamentoRepository;

	DeparamentoServiceImpl(DepartamentoRepository departamentoRepository) {
		this.departamentoRepository = departamentoRepository;
	}
	
	@Override
	public Departamento salvar(DepartamentoDTO departamentoDTO) {
		Departamento departamento = new Departamento(departamentoDTO);
		return this.departamentoRepository.save(departamento);
	}

	@Override
	public Departamento buscarPorCodigo(String codigo) {
		return this.departamentoRepository.BUSCAR_DEPARTAMENTO_POR_CODIGO(codigo);
	}

	@Override
	public List<Departamento> listar() {
		return this.departamentoRepository.BUSCAR_DEPARAMENTO_TODOS();
	}

}
