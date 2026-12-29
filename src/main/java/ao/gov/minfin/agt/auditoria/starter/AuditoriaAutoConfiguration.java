package ao.gov.minfin.agt.auditoria.starter;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfigurationPackage;
import org.springframework.boot.autoconfigure.condition.*;
import org.springframework.boot.autoconfigure.data.jpa.JpaRepositoriesAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import ao.gov.minfin.agt.auditoria.starter.config.auditListener.AuditoriaEventListener;
import ao.gov.minfin.agt.auditoria.starter.config.auditListener.HibernateEventConfig;
import ao.gov.minfin.agt.auditoria.starter.controller.HistoricoController;
import ao.gov.minfin.agt.auditoria.starter.repository.HistoricoDetalheRepository;
import ao.gov.minfin.agt.auditoria.starter.repository.HistoricoRepository;
import ao.gov.minfin.agt.auditoria.starter.service.HistoricoService;

@AutoConfiguration(before = {HibernateJpaAutoConfiguration.class, JpaRepositoriesAutoConfiguration.class})
@AutoConfigurationPackage
@ConditionalOnProperty(name = "auditoria.enabled", matchIfMissing = true, havingValue = "true")
public class AuditoriaAutoConfiguration {

    @Bean
    HibernateEventConfig auditoriaEventos(EntityManagerFactory factory) {
        return new HibernateEventConfig(factory, new AuditoriaEventListener());
    }

    @Bean
    @ConditionalOnMissingBean
    HistoricoService historicoService(HistoricoRepository historicos, HistoricoDetalheRepository detalhes) {
        return new HistoricoService(historicos, detalhes);
    }

    @Configuration(proxyBeanMethods = false)
    @ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
    @ConditionalOnClass(name = "org.springframework.web.servlet.DispatcherServlet")
    @ConditionalOnProperty(name = "auditoria.web.enabled", havingValue = "true")
    static class Web {
        @Bean
        @ConditionalOnMissingBean
        HistoricoController historicoController(HistoricoService service) {
            return new HistoricoController(service);
        }
    }
}
