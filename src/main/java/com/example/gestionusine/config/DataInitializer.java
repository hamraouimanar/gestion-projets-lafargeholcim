package com.example.gestionusine.config;

import com.example.gestionusine.entity.Role;
import com.example.gestionusine.entity.Utilisateur;
import com.example.gestionusine.repository.UtilisateurRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initUsers(
        UtilisateurRepository repo,
        PasswordEncoder encoder) {
        return args -> {

            if (repo.findByUsername("admin") == null) {
                Utilisateur admin = new Utilisateur();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("admin123"));
                admin.setNom("Admin");
                admin.setPrenom("System");
                admin.setEmail("admin@lafargeholcim.ma");
                admin.setRole(Role.ADMIN);
                repo.save(admin);
            }

            if (repo.findByUsername("chef") == null) {
                Utilisateur chef = new Utilisateur();
                chef.setUsername("chef");
                chef.setPassword(encoder.encode("chef123"));
                chef.setNom("Hassan");
                chef.setPrenom("Mohammed");
                chef.setEmail("chef@lafargeholcim.ma");
                chef.setRole(Role.CHEF_PROJET);
                repo.save(chef);
            }

            if (repo.findByUsername("technicien") == null) {
                Utilisateur tech = new Utilisateur();
                tech.setUsername("technicien");
                tech.setPassword(encoder.encode("tech123"));
                tech.setNom("Ali");
                tech.setPrenom("Ahmed");
                tech.setEmail("technicien@lafargeholcim.ma");
                tech.setRole(Role.TECHNICIEN);
                repo.save(tech);
            }

            if (repo.findByUsername("employe") == null) {
                Utilisateur emp = new Utilisateur();
                emp.setUsername("employe");
                emp.setPassword(encoder.encode("emp123"));
                emp.setNom("Karim");
                emp.setPrenom("Sara");
                emp.setEmail("employe@lafargeholcim.ma");
                emp.setRole(Role.UTILISATEUR);
                repo.save(emp);
            }
        };
    }
}