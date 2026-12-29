package ao.gov.minfin.agt.auditoria.api_auditoria.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ao.gov.minfin.agt.auditoria.api_auditoria.dto.HistoricoDTO;
import ao.gov.minfin.agt.auditoria.api_auditoria.dto.HistoricoDTO.Detalhe;
import ao.gov.minfin.agt.auditoria.api_auditoria.dto.HistoricoDTO.Evento;
import ao.gov.minfin.agt.auditoria.api_auditoria.model.Historico;
import ao.gov.minfin.agt.auditoria.api_auditoria.repository.HistoricoDetalheRepository;
import ao.gov.minfin.agt.auditoria.api_auditoria.repository.HistoricoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HistoricoService {
    private final HistoricoRepository historicos;
    private final HistoricoDetalheRepository detalhes;

    @Transactional(readOnly = true)
    public HistoricoDTO consultar(String entidade, String registroId, int pagina, int tamanho) {
        var resultado = historicos.findByTabelaAndRegistroIdOrderByDataEventoDescIdDesc(entidade, registroId, PageRequest.of(pagina, tamanho));
        
        
        var ids = resultado.stream().map(Historico::getId).toList();
        
        
        Map<Long, List<Detalhe>> porEvento = ids.isEmpty() ? Map.of() :
                detalhes.findByHistorico_IdInOrderByIdAsc(ids).stream().collect(Collectors.groupingBy(d -> d.getHistorico().getId(),Collectors.mapping(d -> new Detalhe(d.getCampo(), d.getValorAntigo(),
                                        d.getValorNovo()), Collectors.toList())));

        var eventos = resultado.stream().map(h -> new Evento(h.getId(), h.getDataEvento(),
                h.getTipoEvento(), h.getNomeOperador(), porEvento.getOrDefault(h.getId(), List.of())))
                .toList();
        return new HistoricoDTO(entidade, registroId, pagina, tamanho, resultado.getTotalElements(), resultado.getTotalPages(), eventos);
    }
}
