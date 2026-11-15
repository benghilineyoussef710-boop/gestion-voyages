package com.projet.gestionVoyages.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projet.gestionVoyages.Dto.SignupRequest;
import com.projet.gestionVoyages.Dto.UserDto;
import com.projet.gestionVoyages.Service.auth.AuthService;

import lombok.RequiredArgsConstructor;

@RestController 
@RequestMapping("/api/auth")
@RequiredArgsConstructor 
public class AuthController {
    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<?> signupClient(@RequestBody SignupRequest signupRequest){
        if(authService.hasCustomerWithEmail(signupRequest.getEmail())){
            return new ResponseEntity<>("client existe déja",HttpStatus.NOT_ACCEPTABLE);
        }
        UserDto creeClientDto=authService.creerClient(signupRequest);
        if(creeClientDto==null){
            return new ResponseEntity<>("client non crée",HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(creeClientDto, HttpStatus.CREATED);
    }
}
