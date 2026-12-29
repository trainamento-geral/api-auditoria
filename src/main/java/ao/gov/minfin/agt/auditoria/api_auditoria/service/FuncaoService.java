package ao.gov.minfin.agt.auditoria.api_auditoria.service;

import java.util.List;

import org.springframework.stereotype.Service;

import ao.gov.minfin.agt.auditoria.api_auditoria.dto.FuncaoDTO;
import ao.gov.minfin.agt.auditoria.api_auditoria.model.Funcao;

@Service
public interface FuncaoService {
	Funcao salvar(FuncaoDTO FuncaoDTO);
	Funcao buscarPorCodigo(String codigo);
	List<Funcao> listar();
}
