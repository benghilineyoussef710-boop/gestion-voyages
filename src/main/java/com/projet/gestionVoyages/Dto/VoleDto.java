package com.projet.gestionVoyages.Dto;



import lombok.Data;

@Data 
public class VoleDto {
    private Long id;
    private String type;
    private String depart;
    private String destination;
    private String prix;
}
