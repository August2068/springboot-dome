package fr.simplon.domedespuys.voter;

import fr.simplon.domedespuys.entity.Purchase;
import fr.simplon.domedespuys.entity.User;
import fr.simplon.domedespuys.service.interfaces.IPurchaseService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component("purchaseVoter")
@AllArgsConstructor
public class PurchaseVoter {

    private final IPurchaseService purchaseService;

    public boolean canEdit(String purchaseId, Authentication authentication){
        Purchase purchase = purchaseService.getById(purchaseId);
        if(purchase != null){
            return authentication.getPrincipal() instanceof User currentUser
                    && currentUser.getId().equals(purchase.getUser().getId());
        }
        return false;
    }
}
