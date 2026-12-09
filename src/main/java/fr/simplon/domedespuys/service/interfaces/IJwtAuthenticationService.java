package fr.simplon.domedespuys.service.interfaces;

import fr.simplon.domedespuys.dto.JwtTokenResponse;
import fr.simplon.domedespuys.dto.LoginDTO;

public interface IJwtAuthenticationService {
    JwtTokenResponse authenticate(LoginDTO dto);
}
