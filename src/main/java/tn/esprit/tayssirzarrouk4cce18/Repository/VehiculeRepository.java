package tn.esprit.tayssirzarrouk4cce18.Repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import tn.esprit.tayssirzarrouk4cce18.Domain.CategorieVehicule;
import tn.esprit.tayssirzarrouk4cce18.Domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface VehiculeRepository extends CrudRepository<Vehicule, Long> {

    @Query("SELECT v FROM Vehicule v WHERE v.categorie = :categorie")
    List<Vehicule> chercherParCategorie(@Param("categorie") CategorieVehicule categorie);

    @Query("SELECT v FROM Vehicule v WHERE v.categorie = :categorie AND v.tarifJournalier BETWEEN :tarif1 AND :tarif2")
    List<Vehicule> chercherParCategorieEtTarif(@Param("categorie") CategorieVehicule categorie,
                                               @Param("tarif1") BigDecimal tarif1,
                                               @Param("tarif2") BigDecimal tarif2);

    @Query("SELECT v FROM Vehicule v WHERE v.categorie = :categorie AND v.agence.nom = :nom")
    List<Vehicule> chercherParCategorieEtAgence(@Param("categorie") CategorieVehicule categorie,
                                                @Param("nom") String nom);
}
