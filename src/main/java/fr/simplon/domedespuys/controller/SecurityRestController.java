package fr.simplon.domedespuys.controller;

import fr.simplon.domedespuys.config.jwt.JwtAuthenticationService;
import fr.simplon.domedespuys.dto.JwtTokenResponse;
import fr.simplon.domedespuys.dto.LoginDTO;
import fr.simplon.domedespuys.dto.UserPostDTO;
import fr.simplon.domedespuys.entity.User;
import fr.simplon.domedespuys.service.interfaces.IUserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
@AllArgsConstructor
public class SecurityRestController {

    private JwtAuthenticationService jwtAuthenticationService;

    @PostMapping("/api/login")
    public JwtTokenResponse login(@Valid @RequestBody LoginDTO dto) {
        return jwtAuthenticationService.authenticate(dto);
    }

}
