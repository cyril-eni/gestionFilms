package fr.eni.gestionfilms.api;

import fr.eni.gestionfilms.bo.Membre;
import fr.eni.gestionfilms.dto.MembreDto;
import fr.eni.gestionfilms.service.MembreService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * Documentation d'API ajoutée via les annotations @Tag, @Operation
 * Possibilité de le faire à partir de la JvaDoc : https://springdoc.org/#javadoc-support
 */
@Tag(name = "Membre")
@RestController
@CrossOrigin
@RequestMapping("/membres")
public class MembreRestController {
    @Autowired
    MembreService membreService;

    /**
     * Sur mon Get, j'ajoute l'option d'avoir un filtre de recherche : http://localhost:8080/film?search=eni
     * Si je veux ajouter un paramètre optionnel , ne pas oublier de mettre @RequestParam(required = false)     *
     */
    @GetMapping
    @Operation(summary = "voir les membres")
    public List<Membre> getMembre(){
        return membreService.listMembre();
    }

    /**
     * @RequestBody : permet d'affecter les attributs de l'argument Film avec les attributs JSON de la requête HTTP
     * Si on ouble cette annotation, on va avoir un objet Film vide
     * Si besoin de récupérer un fichier (envoyer avec un input type="file") : @RequestParam("file") MultipartFile file (cf : https://spring.io/guides/gs/uploading-files)
     */
    @PostMapping
    @Operation(summary = "ajouter un membre")
    public Membre postMembre(@Valid  @RequestBody MembreDto membreDto){
        Membre  membre = membreDto.getMembre();
        return membreService.saveMembre(membre);
    }

    /**
     * @PathVariable : permet de récupérer en argument une variable de l'URL de la requête HTTP
     * Ne pas oublier d'ajouter dans l'url de mappin comment retrouver cette variable : ici "/{id}"
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "supprimer un membre")
    public void deleteFilm(@PathVariable Long id){
        membreService.deleteMembre(id);
    }

    /**
     * On peut combiner PathVariable et RequestBody
     */
    @PutMapping("/{id}")
    @Operation(summary = "modifier un membre")
    public void postFilm(@PathVariable Long id, @RequestBody Membre membre){
        membre.setId(id);
        membreService.saveMembre(membre);
    }
}
