package ao.gov.minfin.agt.auditoria.api_auditoria.controller;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import ao.gov.minfin.agt.auditoria.api_auditoria.dto.HistoricoDTO;
import ao.gov.minfin.agt.auditoria.api_auditoria.service.HistoricoService;

@RestController
@RequestMapping("/v1/historico")
public class HistoricoController {
    private final HistoricoService service;

    public HistoricoController(HistoricoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<HistoricoDTO> consultar(
            @RequestParam("entidade") String entidade,
            @RequestParam("registroId") String registroId,
            @RequestParam(value = "pagina", defaultValue = "0") int pagina,
            @RequestParam(value = "tamanho", defaultValue = "20") int tamanho) {
        
    	if (entidade.isBlank() || registroId.isBlank() || pagina < 0 || tamanho < 1 || tamanho > 100 || (long) pagina * tamanho > Integer.MAX_VALUE) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(service.consultar(entidade, registroId, pagina, tamanho));
    }
}
