package tn.esprit.tayssirzarrouk4cce18.Repository;

import org.springframework.data.repository.CrudRepository;
import tn.esprit.tayssirzarrouk4cce18.Domain.CategorieVehicule;
import tn.esprit.tayssirzarrouk4cce18.Domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface VehiculeRepository extends CrudRepository<Vehicule, Long> {

    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    List<Vehicule> findByCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal tarifMin, BigDecimal tarifMax);

    List<Vehicule> findByCategorieAndAgenceNom(CategorieVehicule categorie, String nom);
}
