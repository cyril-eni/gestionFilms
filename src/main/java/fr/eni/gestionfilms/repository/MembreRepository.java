package fr.eni.gestionfilms.repository;

import fr.eni.gestionfilms.bo.Membre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MembreRepository extends JpaRepository<Membre,Long> {
    Membre findByUsername(String username);
}
