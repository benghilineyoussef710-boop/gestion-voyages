package com.projet.gestionVoyages.Service.admin;

import java.util.List;

import com.projet.gestionVoyages.Dto.VoleDto;

public interface AdminService {
    boolean postVole(VoleDto voleDto); 
    List<VoleDto> getAllVole();
    void deleteVole(Long id);

}
