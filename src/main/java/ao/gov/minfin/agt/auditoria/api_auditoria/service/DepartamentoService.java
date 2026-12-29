package ao.gov.minfin.agt.auditoria.api_auditoria.service;

import java.util.List;

import ao.gov.minfin.agt.auditoria.api_auditoria.dto.DepartamentoDTO;
import ao.gov.minfin.agt.auditoria.api_auditoria.model.Departamento;

public interface DepartamentoService {
   Departamento salvar(DepartamentoDTO departamentoDTO);
   Departamento buscarPorCodigo(String codigo);
   List<Departamento> listar();
}
