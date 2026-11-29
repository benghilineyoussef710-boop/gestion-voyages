package com.projet.gestionVoyages.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.projet.gestionVoyages.Entity.Vole;

@Repository 
public interface VoleRepository extends JpaRepository<Vole,Long>{
    
}
