package com.projet.gestionVoyages.Dto;

import com.projet.gestionVoyages.enums.UserRole;

import lombok.Data;

@Data 
public class UserDto {
    private Long id;
    private String nom;
    private String email;
    private UserRole userRole;
}