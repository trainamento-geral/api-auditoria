package ao.gov.minfin.agt.auditoria.starter.dto;

import java.time.LocalDateTime;
import java.util.List;
import ao.gov.minfin.agt.auditoria.starter.model.TipoEventoEnum;

public record HistoricoDTO(String entidade, String registroId, int pagina, int tamanho, long totalEventos, int totalPaginas, List<Evento> eventos) {

    public record Evento(Long id, LocalDateTime dataEvento, TipoEventoEnum operacao, String nomeOperador, List<Detalhe> detalhes) {}

    public record Detalhe(String campo, String valorAntigo, String valorNovo) {}
}
