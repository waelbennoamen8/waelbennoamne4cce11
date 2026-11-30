
package tn.esprit.waelbennoamne4cce11.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.esprit.waelbennoamne4cce11.domaine.Vehicule;
import tn.esprit.waelbennoamne4cce11.domaine.Equipement;
import tn.esprit.waelbennoamne4cce11.domaine.Agence;

import tn.esprit.waelbennoamne4cce11.dto.VehiculeRequestDTO;
import tn.esprit.waelbennoamne4cce11.dto.VehiculeResponseDTO;
import tn.esprit.waelbennoamne4cce11.dto.VehiculeResumeDTO;

import tn.esprit.waelbennoamne4cce11.mapper.VehiculeMapper;

import tn.esprit.waelbennoamne4cce11.exception.ResourceNotFoundException;

import tn.esprit.waelbennoamne4cce11.repository.IVehiculeRepository;
import tn.esprit.waelbennoamne4cce11.repository.IEquipementRepository;
import tn.esprit.waelbennoamne4cce11.repository.IAgenceRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class VehiculeServiceImpl implements IVehiculeService {

    private static final String NOM_RESSOURCE = "Véhicule";

    private final IVehiculeRepository vehiculeRepository;
    private final IEquipementRepository equipementRepository;
    private final IAgenceRepository agenceRepository;
    private final VehiculeMapper vehiculeMapper;

    @Override
    public VehiculeResponseDTO createVehicule(VehiculeRequestDTO dto) {

        Vehicule vehicule = vehiculeMapper.toEntity(dto);

        verifierVehicule(vehicule);

        if (dto.agenceId() == null) {
            throw new IllegalArgumentException(
                    "L'identifiant de l'agence est obligatoire");
        }

        Agence agence = agenceRepository.findById(dto.agenceId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Agence", dto.agenceId()));

        vehicule.setAgence(agence);

        Vehicule saved = vehiculeRepository.save(vehicule);

        return vehiculeMapper.toDto(saved);
    }

    @Override
    public VehiculeResponseDTO updateVehicule(Long id, VehiculeRequestDTO dto) {

        Vehicule existant = vehiculeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(NOM_RESSOURCE, id));

        Vehicule donnees = vehiculeMapper.toEntity(dto);

        verifierVehicule(donnees);

        if (dto.agenceId() == null) {
            throw new IllegalArgumentException(
                    "L'identifiant de l'agence est obligatoire");
        }

        Agence agence = agenceRepository.findById(dto.agenceId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Agence", dto.agenceId()));

        existant.setImmatriculation(donnees.getImmatriculation());
        existant.setMarque(donnees.getMarque());
        existant.setModele(donnees.getModele());
        existant.setCategorie(donnees.getCategorie());
        existant.setTarifJournalier(donnees.getTarifJournalier());
        existant.setAgence(agence);

        Vehicule updated = vehiculeRepository.save(existant);

        return vehiculeMapper.toDto(updated);
    }

    @Override
    public void deleteVehiculeById(Long id) {

        Vehicule vehicule = vehiculeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(NOM_RESSOURCE, id));

        vehiculeRepository.delete(vehicule);
    }

    @Override
    @Transactional(readOnly = true)
    public VehiculeResponseDTO getVehiculeById(Long id) {

        Vehicule vehicule = vehiculeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(NOM_RESSOURCE, id));

        return vehiculeMapper.toDto(vehicule);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> getAllVehicules() {

        return vehiculeMapper.toResumeDtoList(
                vehiculeRepository.findAll());
    }

    @Override
    public VehiculeResponseDTO affecterEquipement(
            Long idVehicule, Long idEquipement) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() ->
                        new ResourceNotFoundException(NOM_RESSOURCE, idVehicule));

        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Équipement", idEquipement));

        vehicule.getEquipements().add(equipement);
        equipement.getVehicules().add(vehicule);

        Vehicule saved = vehiculeRepository.save(vehicule);

        return vehiculeMapper.toDto(saved);
    }

    private void verifierVehicule(Vehicule vehicule) {

        if (vehicule == null) {
            throw new IllegalArgumentException(
                    "Le véhicule ne peut pas être null");
        }

        if (vehicule.getTarifJournalier() == null
                || vehicule.getTarifJournalier().signum() < 0) {
            throw new IllegalArgumentException(
                    "Le tarif journalier doit être positif ou nul");
        }

        if (vehicule.getImmatriculation() == null
                || vehicule.getImmatriculation().isBlank()) {
            throw new IllegalArgumentException(
                    "L'immatriculation est obligatoire");
        }

        if (vehicule.getMarque() == null
                || vehicule.getMarque().isBlank()) {
            throw new IllegalArgumentException(
                    "La marque est obligatoire");
        }

        if (vehicule.getModele() == null
                || vehicule.getModele().isBlank()) {
            throw new IllegalArgumentException(
                    "Le modèle est obligatoire");
        }

        if (vehicule.getCategorie() == null) {
            throw new IllegalArgumentException(
                    "La catégorie du véhicule est obligatoire");
        }
    }
}
