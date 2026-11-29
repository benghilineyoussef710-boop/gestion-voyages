package com.projet.gestionVoyages.Entity;



import com.projet.gestionVoyages.Dto.VoleDto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity 
@Data 
@Table(name = "voles")
public class Vole {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String depart;
    private String destination;
    private String prix;
    private String type ;

    public VoleDto getVoleDto(){
        VoleDto voleDto = new VoleDto();
        voleDto.setDepart(depart);
        voleDto.setDestination(destination);
        voleDto.setType(type);
        voleDto.setPrix(prix);
        return voleDto;
    }
}
