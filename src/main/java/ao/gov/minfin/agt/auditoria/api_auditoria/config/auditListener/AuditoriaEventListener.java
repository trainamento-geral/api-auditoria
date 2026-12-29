package ao.gov.minfin.agt.auditoria.api_auditoria.config.auditListener;

import java.time.LocalDateTime;
import java.util.Objects;

import org.hibernate.StatelessSession;
import org.hibernate.event.spi.EventSource;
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

@Component
public class AuditoriaEventListener implements PostUpdateEventListener, PostInsertEventListener, PostDeleteEventListener {

    @Override
    public void onPostInsert(PostInsertEvent event) {
        movimentoEvento(event.getSession(), event.getPersister(), event.getId(),
                null, event.getState(), TipoEventoEnum.INSERT);
    }

    @Override
    public void onPostUpdate(PostUpdateEvent event) {
        movimentoEvento(event.getSession(), event.getPersister(), event.getId(),
                event.getOldState(), event.getState(), TipoEventoEnum.UPDATE);
    }

    @Override
    public void onPostDelete(PostDeleteEvent event) {
        movimentoEvento(event.getSession(), event.getPersister(), event.getId(),
                event.getDeletedState(), null, TipoEventoEnum.DELETE);
    }

    private void movimentoEvento(EventSource session, EntityPersister persister, Object id,
            Object[] oldState, Object[] newState, TipoEventoEnum tipo) {
        Class<?> classe = persister.getMappedClass();
        if (classe == Historico.class || classe == HistoricoDetalhes.class) {
            return;
        }

        Historico historico = new Historico();
        historico.setTabela(classe.getSimpleName());
        historico.setRegistroId(id.toString());
        historico.setTipoEvento(tipo);
        historico.setNifOperador("SYS[BATCH]");
        historico.setNomeOperador("SYS[BATCH]");
        historico.setDataEvento(LocalDateTime.now());

        // A mesma ligação preserva o rollback sem acrescentar operações à fila em pleno flush.
        session.doWork(connection -> {
            try (StatelessSession audit = session.getFactory().openStatelessSession(connection)) {
                audit.insert(historico);
                String[] campos = persister.getPropertyNames();
                for (int i = 0; i < campos.length; i++) {
                    Object antigo = oldState == null ? null : oldState[i];
                    Object novo = newState == null ? null : newState[i];
                    if (Objects.equals(antigo, novo)) {
                        continue;
                    }

                    HistoricoDetalhes detalhe = new HistoricoDetalhes();
                    detalhe.setHistorico(historico);
                    detalhe.setCampo(campos[i]);
                    detalhe.setValorAntigo(Objects.toString(antigo, null));
                    detalhe.setValorNovo(Objects.toString(novo, null));
                    audit.insert(detalhe);
                }
            }
        });
    }

    @Override
    public boolean requiresPostCommitHandling(EntityPersister persister) {
        return false;
    }
}
