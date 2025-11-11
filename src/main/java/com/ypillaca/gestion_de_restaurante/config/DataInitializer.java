package com.ypillaca.gestion_de_restaurante.config;

import com.ypillaca.gestion_de_restaurante.entity.Usuario;
import com.ypillaca.gestion_de_restaurante.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        // Crear usuario administrador por defecto si no existe
        if (!usuarioRepository.existsByNombreUsuario("admin")) {
            Usuario admin = new Usuario();
            admin.setNombreUsuario("admin");
            admin.setContraseña(passwordEncoder.encode("admin123"));
            admin.setRol(Usuario.Rol.ADMIN);
            admin.setEstado(true);
            usuarioRepository.save(admin);
            System.out.println("Usuario administrador creado: admin / admin123");
        }
        
        // Crear usuario mozo de ejemplo
        if (!usuarioRepository.existsByNombreUsuario("mozo")) {
            Usuario mozo = new Usuario();
            mozo.setNombreUsuario("mozo");
            mozo.setContraseña(passwordEncoder.encode("mozo123"));
            mozo.setRol(Usuario.Rol.MOZO);
            mozo.setEstado(true);
            usuarioRepository.save(mozo);
            System.out.println("Usuario mozo creado: mozo / mozo123");
        }
    }
}

