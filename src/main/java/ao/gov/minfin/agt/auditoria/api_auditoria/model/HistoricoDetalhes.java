package ao.gov.minfin.agt.auditoria.api_auditoria.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "TB_HISTORICO_DETALHE")
@SequenceGenerator(sequenceName = "SEQ_HISTORICO_DETALHE", name = "SEQ_HISTORICO_DETALHE", allocationSize = 1)
public class HistoricoDetalhes {
	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_HISTORICO_DETALHE")    
	@Column(name = "ID")
	private Long id;

    @Column(name = "CAMPO", nullable = false, length = 300)
    private String campo;

    @Column(name = "VALOR_ANTIGO", length = 4000)
    private String valorAntigo;

    @Column(name = "VALOR_NOVO", length = 4000)
    private String valorNovo;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "HISTORICO_ID")
    private Historico historico;
}