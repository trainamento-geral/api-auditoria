package ao.gov.minfin.agt.auditoria.api_auditoria.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ao.gov.minfin.agt.auditoria.api_auditoria.dto.FuncaoDTO;
import ao.gov.minfin.agt.auditoria.api_auditoria.model.Funcao;
import ao.gov.minfin.agt.auditoria.api_auditoria.service.FuncaoService;

@RestController
@RequestMapping("/v1/funcao")
public class FuncaoController {
	private final  FuncaoService funcaoService;

	FuncaoController(FuncaoService funcaoService) {
		this.funcaoService = funcaoService;
	}
	
	@PostMapping("/salvar")
	public Funcao salvar(@RequestBody FuncaoDTO FuncaoDTO) {
		return this.funcaoService.salvar(FuncaoDTO);
	}
	
	@GetMapping("/buscar-por-codigo")
	public Funcao buscarPorCodigo(@RequestParam String codigo) {
		return this.funcaoService.buscarPorCodigo(codigo);
	}
	 
	@GetMapping("/listar")
	public List<Funcao> listar() {
		return this.funcaoService.listar();
	}
}
