package com.sudeisik.eticret;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FavoriRepository extends JpaRepository<Favori, Integer> {
    
    List<Favori> findAll(); 
}