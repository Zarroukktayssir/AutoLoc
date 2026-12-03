package tn.esprit.tayssirzarrouk4cce18.Service.impl;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.tayssirzarrouk4cce18.Domain.Agence;
import tn.esprit.tayssirzarrouk4cce18.Domain.CategorieVehicule;
import tn.esprit.tayssirzarrouk4cce18.Domain.Equipement;
import tn.esprit.tayssirzarrouk4cce18.Domain.Vehicule;
import tn.esprit.tayssirzarrouk4cce18.Repository.AgenceRepository;
import tn.esprit.tayssirzarrouk4cce18.Repository.EquipementRepository;
import tn.esprit.tayssirzarrouk4cce18.Repository.VehiculeRepository;
import tn.esprit.tayssirzarrouk4cce18.Service.VehiculeService;
import tn.esprit.tayssirzarrouk4cce18.WebController.Dto.VehiculeDto;
import tn.esprit.tayssirzarrouk4cce18.WebController.Dto.VehiculeMapper;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class VehiculeServiceImpl implements VehiculeService {

    private final VehiculeRepository vehiculeRepository;
    private final AgenceRepository agenceRepository;
    private final EquipementRepository equipementRepository;
    private final VehiculeMapper vehiculeMapper;

    public VehiculeServiceImpl(VehiculeRepository vehiculeRepository,
                               AgenceRepository agenceRepository,
                               EquipementRepository equipementRepository,
                               VehiculeMapper vehiculeMapper) {
        this.vehiculeRepository = vehiculeRepository;
        this.agenceRepository = agenceRepository;
        this.equipementRepository = equipementRepository;
        this.vehiculeMapper = vehiculeMapper;
    }

    @Override
    public List<Vehicule> getAllVehicules() {
        List<Vehicule> list = new ArrayList<>();
        vehiculeRepository.findAll().forEach(list::add);
        return list;
    }

    @Override
    public Optional<Vehicule> getVehiculeById(Long id) {
        return vehiculeRepository.findById(id);
    }

    @Override
    public Vehicule saveVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteVehicule(Long id) {
        vehiculeRepository.deleteById(id);
    }

    @Override
    @Transactional
    public Vehicule assignVehiculeToAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable : " + idVehicule));
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("Agence introuvable : " + idAgence));
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule unassignVehiculeToAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable : " + idVehicule));
        agenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("Agence introuvable : " + idAgence));
        vehicule.setAgence(null);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule assignVehiculeToEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable : " + idVehicule));
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new EntityNotFoundException("Equipement introuvable : " + idEquipement));
        boolean dejaAffecte = vehicule.getEquipements().stream()
                .anyMatch(e -> e.getIdEquipement().equals(idEquipement));
        if (!dejaAffecte) {
            vehicule.getEquipements().add(equipement);
        }
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule unassignVehiculeToEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable : " + idVehicule));
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new EntityNotFoundException("Equipement introuvable : " + idEquipement));
        boolean dejaAffecte = vehicule.getEquipements().stream()
                .anyMatch(e -> e.getIdEquipement().equals(idEquipement));
        if (dejaAffecte) {
            vehicule.getEquipements().remove(equipement);
        }
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule unassignedEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable : " + idVehicule));
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new EntityNotFoundException("Equipement introuvable : " + idEquipement));
        // on enlève le fils du parent :
        vehicule.getEquipements().remove(equipement);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule addVehiculeAndAssignAgence(Vehicule vehicule, Long idAgence) {
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("Agence introuvable : " + idAgence));
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public List<Vehicule> getVehiculeByCategory(CategorieVehicule categorieVehicule) {
        return vehiculeRepository.findByCategorie(categorieVehicule);
    }

    @Override
    public List<Vehicule> getVehiculesByCategorieAndAgenceNom(CategorieVehicule categorie, String nomAgence) {
        return vehiculeRepository.findByCategorieAndAgenceNom(categorie, nomAgence);
    }

    @Override
    public List<Vehicule> getVehiculesByCategorieAndTarifBetween(CategorieVehicule categorie, BigDecimal tarifMin, BigDecimal tarifMax) {
        return vehiculeRepository.findByCategorieAndTarifJournalierBetween(categorie, tarifMin, tarifMax);
    }

    public VehiculeDto toDto(Vehicule vehicule) {
        return vehiculeMapper.toDto(vehicule);
    }

    @Override
    public VehiculeDto getVehiculeDtoById(Long id) {
        Vehicule vehicule = vehiculeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable : " + id));
        return vehiculeMapper.toDto(vehicule);
    }
}
