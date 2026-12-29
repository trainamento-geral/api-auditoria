package ao.gov.minfin.agt.auditoria.api_auditoria.config.auditListener;



import java.time.LocalDateTime;

import org.hibernate.event.spi.PostDeleteEvent;
import org.hibernate.event.spi.PostDeleteEventListener;
import org.hibernate.event.spi.PostInsertEvent;
import org.hibernate.event.spi.PostInsertEventListener;
import org.hibernate.event.spi.PostUpdateEvent;
import org.hibernate.event.spi.PostUpdateEventListener;
import org.hibernate.persister.entity.EntityPersister;
import org.springframework.stereotype.Component;

import ao.gov.minfin.agt.auditoria.api_auditoria.model.Historico;
import ao.gov.minfin.agt.auditoria.api_auditoria.model.HistoricoDetalhes;
import ao.gov.minfin.agt.auditoria.api_auditoria.model.TipoEventoEnum;
import ao.gov.minfin.agt.auditoria.api_auditoria.repository.HistoricoDetalheRepository;
import ao.gov.minfin.agt.auditoria.api_auditoria.repository.HistoricoRepository;

@Component
public class AuditoriaEventListener implements PostUpdateEventListener, PostInsertEventListener, PostDeleteEventListener {
    //private final UsuarioService usuarioService;
    //private final UsuarioCustomService usuarioCustomService;
    private final HistoricoRepository historicoRepository;
    private final HistoricoDetalheRepository historicoDetalheRepository;

    public AuditoriaEventListener(HistoricoRepository historicoRepository,HistoricoDetalheRepository historicoDetalheRepository) {
    	System.err.println("EFETUANDO LOG GERAL");
        this.historicoRepository        = historicoRepository;
        this.historicoDetalheRepository = historicoDetalheRepository;
        
        //this.usuarioCustomService          = usuarioCustomService;
    }

    
	@Override
	public void onPostInsert(PostInsertEvent event) {
    	//System.err.println("EFETUANDO LOG GERAL NO CENÁRIO DE INSERT");
		//Object entity          = event.getEntity();
		//String[] propertyNames = event.getPersister().getPropertyNames();
        //Object[] newState      = event.getState();
        //String registoEntity   = event.getId().toString();
      
    	//movimentoEvento(entity,propertyNames,null,newState,registoEntity,TipoEventoEnum.INSERT);
	}
    
    @Override
    public void onPostUpdate(PostUpdateEvent event) {
    	System.err.println("EFETUANDO LOG GERAL NO CENÁRIO DE ATUALIZAÇÃO.");
		Object entity = event.getEntity();
       
		String[] propertyNames = event.getPersister().getPropertyNames();
        Object[] oldState      = event.getOldState();
        Object[] newState      = event.getState();
        String registoEntity   = event.getId().toString();
      
    	movimentoEvento(entity,propertyNames,oldState,newState,registoEntity,TipoEventoEnum.UPDATE);
    }

    @Override
	public void onPostDelete(PostDeleteEvent event) {
    	System.err.println("EFETUANDO LOG GERAL NO CENÁRIO DE DELETE.");
		//Object entity = event.getEntity();
		//String[] propertyNames = event.getPersister().getPropertyNames();
        //Object[] newState      = event.getDeletedState();//event.getState();
        //String registoEntity   = event.getId().toString();
        
    	//movimentoEvento(entity,propertyNames,null,newState,registoEntity,TipoEventoEnum.UPDATE);
	}
    
    
	private void movimentoEvento(Object entity,String[] propertyNames,Object[] oldState,Object[] newState,String registoEntity,TipoEventoEnum tipoEventoEnum) {
        Historico historico = new Historico();
        historico.setTabela(entity.getClass().getSimpleName());
        historico.setRegistroId(registoEntity);
        historico.setTipoEvento(tipoEventoEnum);
        
        //UtilizadorDTO utilizadorDTO = usuarioCustomService.getUtilizador();
        
        historico.setNifOperador("SYS[BATCH]");
        historico.setNomeOperador("SYS[BATCH]");
        historico.setDataEvento(LocalDateTime.now());

        historicoRepository.save(historico);

        for (int i = 0; i < propertyNames.length; i++) {

            Object antigo = oldState[i];
            Object novo = newState[i];

            if (!java.util.Objects.equals(antigo, novo)) {
                HistoricoDetalhes detalhe = new HistoricoDetalhes();
                detalhe.setHistorico(historico);
                detalhe.setCampo(propertyNames[i]);
                detalhe.setValorAntigo(antigo != null ? antigo.toString() : null);
                detalhe.setValorNovo(novo != null ? novo.toString() : null);
                historicoDetalheRepository.save(detalhe);
            }
        }
	}

	@Override
	public boolean requiresPostCommitHandling(EntityPersister persister) {
		System.err.println("FINALIZEI O PROCESSO DE INTERAÇÃO COM A BASE DE DADOS...");
		return true; 
	}
}