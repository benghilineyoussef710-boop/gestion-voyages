package com.projet.gestionVoyages.Controller;

import java.io.IOException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projet.gestionVoyages.Dto.VoleDto;
import com.projet.gestionVoyages.Service.admin.AdminService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController 
@RequestMapping("/api/admin")
@RequiredArgsConstructor 
public class AdminController {

    private final AdminService adminService;

    @PostMapping("/vole")
    public ResponseEntity<?> postVole(@ModelAttribute VoleDto voleDto) throws  IOException{
        boolean success = adminService.postVole(voleDto);
        if(success){
            return ResponseEntity.status(HttpStatus.CREATED).build();
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }

    @GetMapping("/voles")
    public ResponseEntity<?> getVoles(){
        return ResponseEntity.ok(adminService.getAllVole());
    }
    
    @DeleteMapping("/vole/{id}")
    public ResponseEntity<?> deleteVole(@PathVariable Long id){
        adminService.deleteVole(id);
        return ResponseEntity.ok(null);
    }

}
