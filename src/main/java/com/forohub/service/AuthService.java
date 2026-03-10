package com.forohub.service;

import com.forohub.model.Usuario;
import com.forohub.repository.UsuarioRepository;
import com.forohub.security.TokenService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public AuthService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder, TokenService tokenService) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;
    }

    public String login(String login, String password) {
        Usuario usuario = usuarioRepository.findByLogin(login)
                .orElseThrow(() -> new org.springframework.security.authentication.BadCredentialsException("Credenciales inválidas"));
        if (!passwordEncoder.matches(password, usuario.getPassword())) {
            throw new org.springframework.security.authentication.BadCredentialsException("Credenciales inválidas");
        }
        return tokenService.generarToken(usuario);
    }
}
