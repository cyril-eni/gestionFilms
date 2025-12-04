package fr.eni.gestionfilms.service.impl;


import fr.eni.gestionfilms.bo.Membre;
import fr.eni.gestionfilms.bo.Film;
import fr.eni.gestionfilms.repository.MembreRepository;
import fr.eni.gestionfilms.repository.FilmRepository;
import fr.eni.gestionfilms.service.MembreService;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

/**
 * Implémentation "bouchon" du  ServiceFilmService en attendant d'avoir la base de donnée (on gère la liste de tâches en mémoire)
 */
@Profile("prod")
@AllArgsConstructor
@Service
public class MembreServiceJpaImpl implements MembreService {
    private MembreRepository membreRepository;
    private PasswordEncoder passwordEncoder;

    @Override
    public List<Membre> listMembre() {
        return membreRepository.findAll();
    }

    @Override
    public Membre saveMembre(Membre membre) {
        // Important : ne pas oublier d'encoder le mot de passe des membres qu'on gère
        membre.setPassword(passwordEncoder.encode(membre.getPassword()));
        membreRepository.save(membre);
        return membre;
    }

    @Override
    public void deleteMembre(Long id) {
        membreRepository.deleteById(id);
    }
}