
package com.electromantencion.ms_usuarios.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class PasswordService {

    private final BCryptPasswordEncoder passwordEncoder;

    public PasswordService() {
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    public String encriptar(String contrasena) {
        return passwordEncoder.encode(contrasena);
    }

    public boolean verificar(String contrasena, String hash) {
        return passwordEncoder.matches(contrasena, hash);
    }
}
