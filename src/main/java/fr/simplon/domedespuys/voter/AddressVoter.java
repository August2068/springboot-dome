package fr.simplon.domedespuys.voter;

import fr.simplon.domedespuys.entity.Address;
import fr.simplon.domedespuys.entity.User;
import fr.simplon.domedespuys.service.interfaces.IAddressService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component("addressVoter")
@AllArgsConstructor
public class AddressVoter {

    private final IAddressService addressService;

    public boolean canEdit(String addressId, Authentication authentication){
        Address address = addressService.getById(addressId);
        if (address !=null){
            return authentication.getPrincipal() instanceof User currentUser
                    && currentUser.getId().equals(address.getUser().getId());
        }
        return false;
    }
}
