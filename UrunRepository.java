package com.sudeisik.eticret;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UrunRepository extends JpaRepository<Urun, Long> {
    List<Urun> findByUrunAdContainingIgnoreCase(String urunAd);
}