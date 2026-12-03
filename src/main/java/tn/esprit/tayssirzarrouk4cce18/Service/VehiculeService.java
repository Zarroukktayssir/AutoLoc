package tn.esprit.tayssirzarrouk4cce18.Service;

import tn.esprit.tayssirzarrouk4cce18.Domain.CategorieVehicule;
import tn.esprit.tayssirzarrouk4cce18.Domain.Vehicule;
import tn.esprit.tayssirzarrouk4cce18.WebController.Dto.VehiculeDto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface VehiculeService {

    List<Vehicule> getAllVehicules();

    Optional<Vehicule> getVehiculeById(Long id);

    Vehicule saveVehicule(Vehicule vehicule);

    void deleteVehicule(Long id);

    Vehicule assignVehiculeToAgence(Long idVehicule, Long idAgence);

    Vehicule unassignVehiculeToAgence(Long idVehicule, Long idAgence);

    Vehicule assignVehiculeToEquipement(Long idVehicule, Long idEquipement);

    Vehicule unassignVehiculeToEquipement(Long idVehicule, Long idEquipement);

    Vehicule unassignedEquipement(Long idVehicule, Long idEquipement);

    Vehicule addVehiculeAndAssignAgence(Vehicule vehicule, Long idAgence);
     List<Vehicule> getVehiculeByCategory(CategorieVehicule categorieVehicule);

    List<Vehicule> getVehiculesByCategorieAndAgenceNom(CategorieVehicule categorie, String nomAgence);

    List<Vehicule> getVehiculesByCategorieAndTarifBetween(CategorieVehicule categorie, BigDecimal tarifMin, BigDecimal tarifMax);

    // VehiculeDto toDto(Vehicule vehicule);

    VehiculeDto getVehiculeDtoById(Long id);
}
