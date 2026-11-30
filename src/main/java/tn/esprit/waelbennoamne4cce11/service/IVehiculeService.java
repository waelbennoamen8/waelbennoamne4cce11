
package tn.esprit.waelbennoamne4cce11.service;

import tn.esprit.waelbennoamne4cce11.dto.VehiculeRequestDTO;
import tn.esprit.waelbennoamne4cce11.dto.VehiculeResponseDTO;
import tn.esprit.waelbennoamne4cce11.dto.VehiculeResumeDTO;
import tn.esprit.waelbennoamne4cce11.domaine.Vehicule;

import java.util.List;

public interface IVehiculeService {

    VehiculeResponseDTO createVehicule(VehiculeRequestDTO dto);

    VehiculeResponseDTO updateVehicule(Long id, VehiculeRequestDTO dto);

    void deleteVehiculeById(Long id);

    VehiculeResponseDTO getVehiculeById(Long id);

    List<VehiculeResumeDTO> getAllVehicules();

    VehiculeResponseDTO affecterEquipement(
            Long idVehicule,
            Long idEquipement
    );
}
