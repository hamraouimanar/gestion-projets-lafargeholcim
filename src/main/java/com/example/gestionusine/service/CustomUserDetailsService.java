package com.example.gestionusine.service;

import com.example.gestionusine.entity.Utilisateur;
import com.example.gestionusine.repository.UtilisateurRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;
import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UtilisateurRepository utilisateurRepository;

    public CustomUserDetailsService(UtilisateurRepository repo) {
        this.utilisateurRepository = repo;
    }

    @Override
    public UserDetails loadUserByUsername(String username)
        throws UsernameNotFoundException {
        Utilisateur u = utilisateurRepository.findByUsername(username);
        if (u == null) {
            throw new UsernameNotFoundException("Utilisateur non trouvé");
        }
        return new User(
            u.getUsername(),
            u.getPassword(),
            Collections.singletonList(
                new SimpleGrantedAuthority("ROLE_" + u.getRole())
            )
        );
    }
}