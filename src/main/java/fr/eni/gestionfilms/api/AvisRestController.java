package fr.eni.gestionfilms.api;

import fr.eni.gestionfilms.bo.Avis;
import fr.eni.gestionfilms.bo.Film;
import fr.eni.gestionfilms.security.UtilisateurSpringSecurity;
import fr.eni.gestionfilms.service.AvisService;
import fr.eni.gestionfilms.service.FilmService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * Documentation d'API ajoutée via les annotations @Tag, @Operation
 * Possibilité de le faire à partir de la JvaDoc : https://springdoc.org/#javadoc-support
 */
@Tag(name = "Avis")
@RestController
@CrossOrigin
@RequestMapping("/films/{filmId}/avis")
public class AvisRestController {
    @Autowired
    AvisService avisService;

    /**
     * Sur mon Get, j'ajoute l'option d'avoir un filtre de recherche : http://localhost:8080/film?search=eni
     * Si je veux ajouter un paramètre optionnel , ne pas oublier de mettre @RequestParam(required = false)     *
     */
    @GetMapping
    @Operation(summary = "voir les avis d'un film")
    public List<Avis> getAvis(@PathVariable Long filmId, @RequestParam(required = false) String search){
        if (search == null || search.isBlank()){
            return avisService.listAvis(filmId);
        }
        else{
            return avisService.searchAvis(filmId, search);
        }
    }

    /**
     * @RequestBody : permet d'affecter les attributs de l'argument Film avec les attributs JSON de la requête HTTP
     * Si on ouble cette annotation, on va avoir un objet Film vide
     * Si besoin de récupérer un fichier (envoyer avec un input type="file") : @RequestParam("file") MultipartFile file (cf : https://spring.io/guides/gs/uploading-files)
     */
    @PostMapping
    @Operation(summary = "ajouter un avis")
    public Avis postAvis(@PathVariable Long filmId, @Valid  @RequestBody Avis avis, Authentication authentication){
        UtilisateurSpringSecurity utilisateurConnecte = (UtilisateurSpringSecurity) authentication.getPrincipal();
        // on ajoute le membre connecte à l'avis
        if (utilisateurConnecte != null) {
            avis.setMembre(utilisateurConnecte.getMembre());
        }
        return avisService.saveAvis(filmId, avis);
    }

    /**
     * @PathVariable : permet de récupérer en argument une variable de l'URL de la requête HTTP
     * Ne pas oublier d'ajouter dans l'url de mappin comment retrouver cette variable : ici "/{id}"
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "supprimer un avis")
    public void deleteFilm(@PathVariable Long id){
        avisService.deleteAvis(id);
    }

    /**
     * On peut combiner PathVariable et RequestBody
     */
    @PutMapping("/{id}")
    @Operation(summary = "modifier un avis")
    public void postFilm(@PathVariable Long filmId, @PathVariable Long id, @RequestBody Avis avis){
        avis.setId(id);
        avisService.saveAvis(filmId,avis);
    }
}
