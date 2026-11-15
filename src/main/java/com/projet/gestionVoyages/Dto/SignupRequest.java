package com.projet.gestionVoyages.Dto;

import lombok.Data;

@Data 
public class SignupRequest {
    private String email;
    private String nom;
    private String password;  
}
