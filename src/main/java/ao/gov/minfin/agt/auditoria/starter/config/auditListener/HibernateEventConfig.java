package ao.gov.minfin.agt.auditoria.starter.config.auditListener;

import jakarta.annotation.PostConstruct;

import org.hibernate.engine.spi.SessionFactoryImplementor;
import org.hibernate.event.service.spi.EventListenerRegistry;
import org.hibernate.event.spi.EventType;

import jakarta.persistence.EntityManagerFactory;

public class HibernateEventConfig {

    private final EntityManagerFactory emf;
    private final AuditoriaEventListener listener;

    public HibernateEventConfig(EntityManagerFactory emf, AuditoriaEventListener listener) {
        this.emf = emf;
        this.listener = listener;
    }

    @PostConstruct
    public void registerListeners() {
        SessionFactoryImplementor sessionFactory = emf.unwrap(SessionFactoryImplementor.class);

        EventListenerRegistry registry = sessionFactory.getServiceRegistry().getService(EventListenerRegistry.class);

        registry.getEventListenerGroup(EventType.POST_UPDATE).appendListener(listener);
        registry.getEventListenerGroup(EventType.POST_INSERT).appendListener(listener);
        registry.getEventListenerGroup(EventType.POST_DELETE).appendListener(listener);
    }
}