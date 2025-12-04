package fr.eni.gestionfilms.security;


import fr.eni.gestionfilms.bo.Membre;
import fr.eni.gestionfilms.repository.MembreRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Lorsque je crée un service qui implémente UserDetailsService
 * Je dois dire à Spring comment il récupère un utilisateur à partir du username/password qu'il aura extrait de la requête HTTP
 * Pour ca, je dois overrider la méthode : UserDetails loadUserByUsername(String username)
 */
@Service
@AllArgsConstructor
public class MyUserDetailsService implements UserDetailsService {
    private MembreRepository membreRepository;
    /*
    * TODO: Utiliser un MembreRepository pour gérer les utilisateurs en base de donnée
     List<Membre> membres = new ArrayList<>();

    public MyUserDetailsService(PasswordEncoder passwordEncoder) {
        Membre m1 = new Membre("Cyril", "Mace", "membre1", passwordEncoder.encode("membre1"), false);
        Membre m2 = new Membre("Eric", "Legrand", "membre2", passwordEncoder.encode("membre2"), false);
        Membre m3 = new Membre("Patricia", "Martin", "admin", passwordEncoder.encode("admin"), true);
        membres.add(m1);
        membres.add(m2);
        membres.add(m3);
        }
    */


    /**
     * Méthode qui explique à Spring Security comment on récupère un utilisateur à partir d'un username
     */
    @Override
    public UserDetails loadUserByUsername(String username) {
        Membre membre = membreRepository.findByUsername(username);
        if (membre == null) {
            throw new UsernameNotFoundException(username);
        }
        return new UtilisateurSpringSecurity(membre);
    }
}