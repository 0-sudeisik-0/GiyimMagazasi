package com.sudeisik.eticret;

import jakarta.persistence.*;

@Entity
@Table(name = "favoriler")
public class Favori {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int favoriId;
    
    @ManyToOne
    @JoinColumn(name = "urun_id") 
    private Urun urun;

    
    public int getFavoriId() {
        return favoriId;
    }

    public void setFavoriId(int favoriId) {
        this.favoriId = favoriId;
    }

    public Urun getUrun() {
        return urun;
    }

    public void setUrun(Urun urun) {
        this.urun = urun;
    }
}