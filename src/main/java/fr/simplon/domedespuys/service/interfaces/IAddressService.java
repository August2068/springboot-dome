package fr.simplon.domedespuys.service.interfaces;

import fr.simplon.domedespuys.dto.AddressDTO;
import fr.simplon.domedespuys.entity.Address;
import fr.simplon.domedespuys.entity.User;

public interface IAddressService extends
        IUpdate<Address, AddressDTO>,
        ICreateForUser<Address, AddressDTO>,
        IDelete,
        IGetItem<Address>
{
}
