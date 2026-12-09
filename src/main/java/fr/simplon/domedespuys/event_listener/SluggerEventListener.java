package fr.simplon.domedespuys.event_listener;

import fr.simplon.domedespuys.entity.SluggerInterface;
import fr.simplon.domedespuys.utils.Slugger;
import lombok.AllArgsConstructor;
import org.hibernate.event.spi.PreInsertEvent;
import org.hibernate.event.spi.PreInsertEventListener;
import org.hibernate.event.spi.PreUpdateEvent;
import org.hibernate.event.spi.PreUpdateEventListener;
import org.hibernate.persister.entity.EntityPersister;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class SluggerEventListener implements PreInsertEventListener, PreUpdateEventListener {

    private Slugger slugger;

    @Override
    public boolean onPreInsert(PreInsertEvent event) {
        Object entity = event.getEntity();
        setSlugger(entity, event.getState(), event.getPersister());
        return false;
    }

    @Override
    public boolean onPreUpdate(PreUpdateEvent event) {
        Object entity = event.getEntity();
        setSlugger(entity, event.getState(), event.getPersister());
        return false;
    }

    private void setSlugger(Object entity, Object[] state, EntityPersister persister){
        if(entity instanceof SluggerInterface entityToSlug){
            String slug = slugger.slugify(entityToSlug.getField());
            entityToSlug.setSlug(slug);
            String[] propertyNames = persister.getPropertyNames();
            // INSERT INTO brand (label, logo, slug) => persister.getPropertyNames : les colonnes nécessaires pour l'INSERT
            // VALUES (state[0], state[1], state[2]) => state : les valeurs des colonnes
            for (int i = 0; i < propertyNames.length; i++) {
                if ("slug".equals(propertyNames[i])) {
                    state[i] = slug;
                    break;
                }
            }
        }
    }
}
