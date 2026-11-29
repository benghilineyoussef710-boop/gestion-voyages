package com.projet.gestionVoyages.Controller;

import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projet.gestionVoyages.Dto.AuthenticationRequest;
import com.projet.gestionVoyages.Dto.AuthenticationResponse;
import com.projet.gestionVoyages.Dto.SignupRequest;
import com.projet.gestionVoyages.Dto.UserDto;
import com.projet.gestionVoyages.Entity.User;
import com.projet.gestionVoyages.Repository.UserRepository;
import com.projet.gestionVoyages.Service.auth.AuthService;
import com.projet.gestionVoyages.Service.jwt.UserService;
import com.projet.gestionVoyages.utils.JWTUtil;

import lombok.RequiredArgsConstructor;

@RestController 
@RequestMapping("/api/auth")
@RequiredArgsConstructor 
public class AuthController {
    
    private final UserService userService;
    private final AuthService authService;

    private final AuthenticationManager authenticationManager;

    private final JWTUtil jwtUtil;

    private final UserRepository userRepository;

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

    @PostMapping("/login")
    public AuthenticationResponse createAuthenticationToken(@RequestBody AuthenticationRequest authenticationRequest  )  throws 
                BadCredentialsException
                ,DisabledException
                ,UsernameNotFoundException {
            try{
                authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authenticationRequest.getEmail() , authenticationRequest.getPassword()));
            }catch(BadCredentialsException e){
                throw new BadCredentialsException("mot de passe où addresse incorrecte");
            }
            final UserDetails userDetails=userService.userDetailsService().loadUserByUsername(authenticationRequest.getEmail());
            Optional<User> optionalUser=userRepository.findFirstByEmail(userDetails.getUsername());
            final String jwt = jwtUtil.generateToken(userDetails);
            AuthenticationResponse authenticationResponse = new AuthenticationResponse();
            if(optionalUser.isPresent()){
                authenticationResponse.setJwt(jwt);
                authenticationResponse.setUserId(optionalUser.get().getId());
                authenticationResponse.setUserRole(optionalUser.get().getUserRole());
            }
        return authenticationResponse;
    }
    

}
