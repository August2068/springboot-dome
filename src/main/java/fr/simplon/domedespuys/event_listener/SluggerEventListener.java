package fr.simplon.domedespuys.event_listener;

import fr.simplon.domedespuys.entity.SluggerInterface;
import fr.simplon.domedespuys.utils.Slugger;
import lombok.AllArgsConstructor;
import org.hibernate.event.spi.PreInsertEvent;
import org.hibernate.event.spi.PreInsertEventListener;
import org.hibernate.event.spi.PreUpdateEvent;
import org.hibernate.event.spi.PreUpdateEventListener;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class SluggerEventListener implements PreInsertEventListener, PreUpdateEventListener {

    private Slugger slugger;

    @Override
    public boolean onPreInsert(PreInsertEvent event) {
        Object entity = event.getEntity();
        setSlugger(entity);
        return false;
    }

    @Override
    public boolean onPreUpdate(PreUpdateEvent event) {
        Object entity = event.getEntity();
        setSlugger(entity);
        return false;
    }

    private void setSlugger(Object entity){
        if(entity instanceof SluggerInterface entityToSlug){
            entityToSlug.setSlug(slugger.slugify(entityToSlug.getField()));
        }
    }
}
