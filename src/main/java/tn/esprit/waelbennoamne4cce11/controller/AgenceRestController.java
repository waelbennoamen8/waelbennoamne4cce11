
package tn.esprit.waelbennoamne4cce11.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.waelbennoamne4cce11.domaine.Agence;
import tn.esprit.waelbennoamne4cce11.service.IAgenceService;

import java.util.List;

@Tag(
        name = "Agences",
        description = "API REST de gestion des agences"
)
@RestController
@RequestMapping("/api/agences")
public class AgenceRestController {

    private final IAgenceService agenceService;

    public AgenceRestController(IAgenceService agenceService) {
        this.agenceService = agenceService;
    }

    // CREATE
    @Operation(
            summary = "Créer une agence",
            description = "Ajoute une nouvelle agence dans la base de données"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Agence créée"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Agence create(@RequestBody Agence agence) {
        return agenceService.create(agence);
    }

    // READ ALL
    @Operation(
            summary = "Lister toutes les agences",
            description = "Retourne la liste de toutes les agences"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Liste des agences récupérée"
    )
    @GetMapping
    public List<Agence> findAll() {
        return agenceService.findAll();
    }

    // READ BY ID
    @Operation(
            summary = "Consulter une agence",
            description = "Recherche une agence par son identifiant"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Agence trouvée"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable")
    })
    @GetMapping("/{id}")
    public Agence findById(
            @Parameter(description = "Identifiant de l'agence")
            @PathVariable Long id
    ) {
        return agenceService.findById(id);
    }

    // UPDATE
    @Operation(
            summary = "Modifier une agence",
            description = "Met à jour une agence existante"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Agence modifiée"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable")
    })
    @PutMapping("/{id}")
    public Agence update(
            @Parameter(description = "Identifiant de l'agence")
            @PathVariable Long id,
            @RequestBody Agence agence
    ) {
        return agenceService.update(id, agence);
    }

    // DELETE
    @Operation(
            summary = "Supprimer une agence",
            description = "Supprime une agence par son identifiant"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Agence supprimée"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(
            @Parameter(description = "Identifiant de l'agence")
            @PathVariable Long id
    ) {
        agenceService.deleteById(id);
    }
}
