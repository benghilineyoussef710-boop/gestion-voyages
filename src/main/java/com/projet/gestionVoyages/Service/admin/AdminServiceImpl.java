package com.projet.gestionVoyages.Service.admin;

import java.util.List;
import java.util.stream.Collectors;


import org.springframework.stereotype.Service;

import com.projet.gestionVoyages.Dto.VoleDto;
import com.projet.gestionVoyages.Entity.Vole;
import com.projet.gestionVoyages.Repository.VoleRepository;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class AdminServiceImpl implements AdminService {

    private final VoleRepository voleRepository;

    @Override 
    public boolean postVole(VoleDto voleDto){

        try{
        Vole vole = new Vole();
        vole.setDepart(voleDto.getDepart());
        vole.setDestination(voleDto.getDestination());
        vole.setPrix(voleDto.getPrix());
        vole.setType(voleDto.getType());
        voleRepository.save(vole);
        return true;
        }catch(Exception e){
            return false;
        }
    }
    @Override 
    public List<VoleDto> getAllVole(){
        return voleRepository.findAll().stream().map(Vole::getVoleDto).collect(Collectors.toList());
    }
    @Override
    public void deleteVole(Long id){
        voleRepository.deleteById(id);
    }
}
