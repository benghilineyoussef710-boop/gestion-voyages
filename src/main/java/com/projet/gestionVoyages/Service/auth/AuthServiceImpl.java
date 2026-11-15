package com.projet.gestionVoyages.Service.auth;

import org.springframework.stereotype.Service;

import com.projet.gestionVoyages.Dto.SignupRequest;
import com.projet.gestionVoyages.Dto.UserDto;
import com.projet.gestionVoyages.Entity.User;
import com.projet.gestionVoyages.Repository.UserRepository;
import com.projet.gestionVoyages.enums.UserRole;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor  
public class AuthServiceImpl implements AuthService{
    private final UserRepository userRepository;
    @Override 
    public UserDto creerClient(SignupRequest signupRequest){
        User user = new User();
        user.setNom(signupRequest.getNom());
        user.setEmail(signupRequest.getEmail());
        user.setPassword(signupRequest.getPassword());
        user.setUserRole(UserRole.CLIENT);
        User clientCrée = userRepository.save(user);
        UserDto userDto = new UserDto();
        userDto.setId(clientCrée.getId());
        return userDto;
    }
    @Override 
    public boolean hasCustomerWithEmail(String email){
        return  userRepository.findFirstByEmail(email).isPresent();
     }
}