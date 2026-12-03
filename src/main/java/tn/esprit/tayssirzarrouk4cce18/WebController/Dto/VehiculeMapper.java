package tn.esprit.tayssirzarrouk4cce18.WebController.Dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.tayssirzarrouk4cce18.Domain.Vehicule;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    @Mapping(source = "immatriculation", target = "immatriculation")
    @Mapping(source = "marque", target = "marque")
    @Mapping(source = "modele", target = "modele")
    @Mapping(source = "categorie", target = "categorie")
    @Mapping(source = "tarifJournalier", target = "tarifJournalier")
    @Mapping(source = "agence.nom", target = "nomAgence")
    @Mapping(target = "id", ignore = true)
    VehiculeDto toDto(Vehicule vehicule);

    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "statut", ignore = true)
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "maintenances", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Vehicule toEntity(VehiculeDto vehiculeDto);
}
