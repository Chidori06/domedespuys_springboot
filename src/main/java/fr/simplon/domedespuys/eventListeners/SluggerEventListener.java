package fr.simplon.domedespuys.eventListeners;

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
public class SluggerEventListener implements PreInsertEventListener,PreUpdateEventListener {

    private Slugger slugger;

//    public void giveSlug (SluggerInterface si){
//        si.setSlug(this.slugger.slugify(si.getFields()));
//    }

    @Override
    public boolean onPreInsert(PreInsertEvent event) {
        Object entity = event.getEntity();
        if(entity instanceof SluggerInterface si){
            si.setSlug(this.slugger.slugify(si.getFields()));
        }
        return false;
    }

    @Override
    public boolean onPreUpdate(PreUpdateEvent event) {
        Object entity = event.getEntity();
        if(entity instanceof SluggerInterface si){
            si.setSlug(this.slugger.slugify(si.getFields()));
        }
        return false;
    }
}
