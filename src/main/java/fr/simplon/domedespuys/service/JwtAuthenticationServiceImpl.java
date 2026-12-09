package fr.simplon.domedespuys.service;

import fr.simplon.domedespuys.configuration.jwt.JwtTokenUtil;
import fr.simplon.domedespuys.dto.JwtTokenResponse;
import fr.simplon.domedespuys.dto.LoginDTO;
import fr.simplon.domedespuys.entity.User;
import fr.simplon.domedespuys.service.interfaces.IJwtAuthenticationService;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class JwtAuthenticationServiceImpl implements IJwtAuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenUtil jwtTokenUtil;

    @Override
    public JwtTokenResponse authenticate(LoginDTO dto) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.username(), dto.password()));
        User user = (User) auth.getPrincipal();
        assert user != null;
        return new JwtTokenResponse(jwtTokenUtil.generateToken(user));
    }
}
