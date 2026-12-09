package fr.simplon.domedespuys.controller;

import com.fasterxml.jackson.annotation.JsonView;
import fr.simplon.domedespuys.dto.JwtTokenResponse;
import fr.simplon.domedespuys.dto.LoginDTO;
import fr.simplon.domedespuys.dto.UserPostDTO;
import fr.simplon.domedespuys.entity.User;
import fr.simplon.domedespuys.service.interfaces.IJwtAuthenticationService;
import fr.simplon.domedespuys.service.interfaces.IUserService;
import fr.simplon.domedespuys.view.UserView;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
@RequestMapping("/api/noauth")
public class SecurityController {
    private IUserService userService;
    private IJwtAuthenticationService jwtAuthenticationService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    @JsonView(UserView.UserViewDetail.class)
    public User createUser(@Valid @RequestBody UserPostDTO dto){
        return userService.create(dto);
    }

    @PostMapping("/login")
    public JwtTokenResponse login(@Valid @RequestBody LoginDTO dto) {
        return jwtAuthenticationService.authenticate(dto);
    }
}
