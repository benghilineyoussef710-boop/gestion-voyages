package com.projet.gestionVoyages.Service.auth;

import com.projet.gestionVoyages.Dto.SignupRequest;
import com.projet.gestionVoyages.Dto.UserDto;

public interface AuthService {
    UserDto creerClient(SignupRequest signupRequest);
    boolean hasCustomerWithEmail(String email);
}
