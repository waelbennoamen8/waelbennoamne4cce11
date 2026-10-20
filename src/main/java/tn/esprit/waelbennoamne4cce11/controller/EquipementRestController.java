
package tn.esprit.waelbennoamne4cce11.controller;

import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.waelbennoamne4cce11.domaine.Equipement;
import tn.esprit.waelbennoamne4cce11.service.IEquipementService;

import java.util.List;

@Tag(
        name = "Équipements",
        description = "API REST de gestion des équipements"
)
@RestController
@RequestMapping("/api/equipements")
public class EquipementRestController {

    private final IEquipementService equipementService;

    // Injection du service par constructeur
    public EquipementRestController(
            IEquipementService equipementService) {
        this.equipementService = equipementService;
    }

    // CREATE
    @Operation(
            summary = "Créer un équipement",
            description = "Ajoute un nouvel équipement"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Équipement créé"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Libellé invalide"
            )
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Equipement create(
            @Valid @RequestBody Equipement equipement) {
        return equipementService.create(equipement);
    }

    // READ ALL
    @Operation(
            summary = "Lister tous les équipements",
            description = "Retourne la liste des équipements"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Liste des équipements récupérée"
    )
    @GetMapping
    public List<Equipement> findAll() {
        return equipementService.findAll();
    }

    // READ BY ID
    @Operation(
            summary = "Consulter un équipement",
            description = "Recherche un équipement par son identifiant"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Équipement trouvé"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Équipement introuvable"
            )
    })
    @GetMapping("/{id}")
    public Equipement findById(
            @Parameter(description = "Identifiant de l'équipement")
            @PathVariable Long id) {
        return equipementService.findById(id);
    }

    // UPDATE
    @Operation(
            summary = "Modifier un équipement",
            description = "Met à jour un équipement existant"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Équipement modifié"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Libellé invalide"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Équipement introuvable"
            )
    })
    @PutMapping("/{id}")
    public Equipement update(
            @Parameter(description = "Identifiant de l'équipement")
            @PathVariable Long id,
            @Valid @RequestBody Equipement equipement) {
        return equipementService.update(id, equipement);
    }

    // DELETE
    @Operation(
            summary = "Supprimer un équipement",
            description = "Supprime un équipement par son identifiant"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Équipement supprimé"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Équipement introuvable"
            )
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(
            @Parameter(description = "Identifiant de l'équipement")
            @PathVariable Long id) {
        equipementService.deleteById(id);
    }
}
