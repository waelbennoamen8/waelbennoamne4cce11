
package tn.esprit.waelbennoamne4cce11.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import tn.esprit.waelbennoamne4cce11.dto.VehiculeRequestDTO;
import tn.esprit.waelbennoamne4cce11.dto.VehiculeResponseDTO;
import tn.esprit.waelbennoamne4cce11.dto.VehiculeResumeDTO;
import tn.esprit.waelbennoamne4cce11.service.IVehiculeService;

import java.util.List;

@Tag(
        name = "Véhicules",
        description = "API REST de gestion des véhicules"
)
@RestController
@RequestMapping("/api/vehicules")
public class VehiculeRestController {

    private final IVehiculeService vehiculeService;

    public VehiculeRestController(IVehiculeService vehiculeService) {
        this.vehiculeService = vehiculeService;
    }

    // CREATE
    @Operation(
            summary = "Créer un véhicule",
            description = "Ajoute un véhicule après validation des données"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Véhicule créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeResponseDTO createVehicule(
            @Valid @RequestBody VehiculeRequestDTO dto) {

        return vehiculeService.createVehicule(dto);
    }

    // READ ALL
    @Operation(
            summary = "Lister tous les véhicules",
            description = "Retourne la liste simplifiée des véhicules"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Liste des véhicules récupérée"
    )
    @GetMapping
    public List<VehiculeResumeDTO> getAllVehicules() {

        return vehiculeService.getAllVehicules();
    }

    // AFFECTER UN EQUIPEMENT
    @Operation(
            summary = "Affecter un équipement à un véhicule"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Équipement affecté"),
            @ApiResponse(responseCode = "404", description = "Véhicule ou équipement introuvable")
    })
    @PostMapping("/{idVehicule}/equipements/{idEquipement}")
    public VehiculeResponseDTO affecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        return vehiculeService.affecterEquipement(
                idVehicule,
                idEquipement
        );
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
    public VehiculeResponseDTO getVehiculeById(
            @Parameter(description = "Identifiant du véhicule")
            @PathVariable Long id) {

        return vehiculeService.getVehiculeById(id);
    }

    // UPDATE
    @Operation(
            summary = "Modifier un véhicule",
            description = "Met à jour les informations d'un véhicule après validation"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule modifié"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Véhicule ou agence introuvable")
    })
    @PutMapping("/{id}")
    public VehiculeResponseDTO updateVehicule(
            @Parameter(description = "Identifiant du véhicule")
            @PathVariable Long id,
            @Valid @RequestBody VehiculeRequestDTO dto) {

        return vehiculeService.updateVehicule(id, dto);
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
            @PathVariable Long id) {

        vehiculeService.deleteVehiculeById(id);
    }
}
