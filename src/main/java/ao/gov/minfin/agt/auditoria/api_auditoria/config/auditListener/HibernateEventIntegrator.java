package ao.gov.minfin.agt.auditoria.api_auditoria.config.auditListener;

import org.hibernate.boot.Metadata;
import org.hibernate.engine.spi.SessionFactoryImplementor;
import org.hibernate.integrator.spi.Integrator;
import org.hibernate.service.spi.SessionFactoryServiceRegistry;
import org.springframework.context.annotation.Configuration;



@Configuration
public class HibernateEventIntegrator implements Integrator {

    private final AuditoriaEventListener listener;

    public HibernateEventIntegrator(AuditoriaEventListener listener) {
        this.listener = listener;
    }

    @Override
    public void integrate(Metadata metadata,SessionFactoryImplementor sessionFactory,SessionFactoryServiceRegistry serviceRegistry) {
        sessionFactory.getServiceRegistry()
            .getService(org.hibernate.event.service.spi.EventListenerRegistry.class)
            .getEventListenerGroup(org.hibernate.event.spi.EventType.POST_UPDATE)
            .appendListener(listener);
    }

    @Override
    public void disintegrate(SessionFactoryImplementor sessionFactory,SessionFactoryServiceRegistry serviceRegistry) {
    }
}