package fr.eni.gestionfilms.api;


import fr.eni.gestionfilms.bo.Membre;
import fr.eni.gestionfilms.security.UtilisateurSpringSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
@RequestMapping("/user")
public class UserController {


    /**
     * On peut injecter un bean de type Authentication dans nos controller/services etc...
     * Cela va nous permettre de récupérer l'utilisateur connecté courant
     */
    @GetMapping
    public Membre getConnectedUser(Authentication authentication) {
        if (authentication == null || authentication.getPrincipal() == null){
            return null;
        }
        UtilisateurSpringSecurity utilisateurConnecte = (UtilisateurSpringSecurity) authentication.getPrincipal();
        return utilisateurConnecte.getMembre();
    }
}