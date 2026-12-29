package ao.gov.minfin.agt.auditoria.api_auditoria.model;

import java.time.LocalDateTime;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="TB_HISTORICO")
@SequenceGenerator(name = "SEQ_SAFT_HISTORICO", sequenceName = "SEQ_SAFT_HISTORICO", allocationSize = 1)
public class Historico {

	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_HISTORICO")
	@Column(name = "ID")
    private Long id;
	
	@Column(name = "TABELA", nullable = false, length = 300)
    private String tabela;

    @Column(name = "REGISTRO_ID", nullable = false, length = 50)
    private String registroId;

    @Column(name = "OPERACAO", nullable = false, length = 30)
    private TipoEventoEnum tipoEvento;

    @Column(name = "NIF_OPERADOR", nullable = false, length = 100)
    private String nifOperador;

    @Column(name = "NOME_OPERADOR", nullable = false, length = 300)
    private String nomeOperador;

    @Column(name = "DATA_EVENTO")
    private LocalDateTime dataEvento;

    @Column(name="CDRF")
    private String cdrf;

    @Column(name="DSRF")
    private String dsrf;


}