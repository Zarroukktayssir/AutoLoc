package tn.esprit.tayssirzarrouk4cce18.WebController.Dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.tayssirzarrouk4cce18.Domain.Vehicule;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(source = "immatriculation", target = "immatriculation")
    @Mapping(source = "marque", target = "marque")
    @Mapping(source = "modele", target = "modele")
    @Mapping(source = "categorie", target = "categorie")
    @Mapping(source = "tarifJournalier", target = "tarifJournalier")
    @Mapping(target = "statut", ignore = true)
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    VehiculeDto toDto(Vehicule vehicule);

    Vehicule toEntity(VehiculeDto vehiculeDto);
}
