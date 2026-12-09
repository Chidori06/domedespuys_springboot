package fr.simplon.domedespuys.service;

import fr.simplon.domedespuys.eventListeners.SluggerEventListener;
import jakarta.annotation.PostConstruct;
import jakarta.persistence.EntityManagerFactory;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.hibernate.engine.spi.SessionFactoryImplementor;
import org.hibernate.event.service.spi.EventListenerRegistry;
import org.hibernate.event.spi.EventType;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class RegisterHibernateListener {
    private final EntityManagerFactory entityManagerFactory;

    private final SluggerEventListener sluggerEventListener;

    @PostConstruct
    private void init() {
        SessionFactoryImplementor sessionFactory =
                this.entityManagerFactory.unwrap(SessionFactoryImplementor.class);
        EventListenerRegistry registry = sessionFactory.getServiceRegistry().getService(EventListenerRegistry.class);
        assert registry != null;
        registry.getEventListenerGroup(EventType.PRE_INSERT).appendListener(sluggerEventListener);
        registry.getEventListenerGroup(EventType.PRE_UPDATE).appendListener(sluggerEventListener);
    }
}
