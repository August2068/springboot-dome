package fr.simplon.domedespuys.service.interfaces;

import fr.simplon.domedespuys.dto.UserPostDTO;
import fr.simplon.domedespuys.dto.UserPutDTO;
import fr.simplon.domedespuys.entity.User;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface IUserService extends
        IGetItem<User>,
        ICreate<User, UserPostDTO>,
        IUpdate<User, UserPutDTO>,
        IDelete,
        UserDetailsService
{
}
