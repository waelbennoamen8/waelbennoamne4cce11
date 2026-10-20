
package tn.esprit.waelbennoamne4cce11.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.waelbennoamne4cce11.domaine.Vehicule;
import tn.esprit.waelbennoamne4cce11.service.IVehiculeService;

import java.util.List;

@Tag(
        name = "Véhicules",
        description = "API REST de gestion des véhicules"
)
@RestController
@RequestMapping("/api/vehicules")
public class VehiculeRestController {

    private final IVehiculeService vehiculeServices;

    public VehiculeRestController(IVehiculeService vehiculeServices) {
        this.vehiculeServices = vehiculeServices;
    }

    // CREATE
    @Operation(
            summary = "Créer un véhicule",
            description = "Ajoute un nouveau véhicule dans la base de données"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Véhicule créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Vehicule createVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeServices.createVehicule(vehicule);
    }

    // READ ALL
    @Operation(
            summary = "Lister tous les véhicules",
            description = "Retourne la liste des véhicules disponibles"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Liste des véhicules récupérée"
    )
    @GetMapping
    public List<Vehicule> getAllVehicules() {
        return vehiculeServices.getAllVehicules();
    }

    // READ BY ID
    @Operation(
            summary = "Consulter un véhicule",
            description = "Recherche un véhicule par son identifiant"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule trouvé"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    @GetMapping("/{id}")
    public Vehicule getVehiculeById(
            @Parameter(description = "Identifiant du véhicule")
            @PathVariable Long id
    ) {
        return vehiculeServices.getVehiculeById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Véhicule introuvable"
                        )
                );
    }

    // UPDATE
    @Operation(
            summary = "Modifier un véhicule",
            description = "Met à jour les informations d'un véhicule"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule modifié"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    @PutMapping("/{id}")
    public Vehicule updateVehicule(
            @Parameter(description = "Identifiant du véhicule")
            @PathVariable Long id,
            @RequestBody Vehicule vehicule
    ) {
        vehicule.setIdVehicule(id);
        return vehiculeServices.updateVehicule(vehicule);
    }

    // DELETE
    @Operation(
            summary = "Supprimer un véhicule",
            description = "Supprime un véhicule par son identifiant"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Véhicule supprimé"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteVehicule(
            @Parameter(description = "Identifiant du véhicule")
            @PathVariable Long id
    ) {
        vehiculeServices.deleteVehiculeById(id);
    }
}
