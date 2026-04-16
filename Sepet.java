package com.sudeisik.eticret;

import jakarta.persistence.*;

@Entity
@Table(name = "sepet") 
public class Sepet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int sepetId;

    private int urunId; 

    private int adet = 1; 
    
    public Sepet() {}

    
    public int getSepetId() { return sepetId; }
    public void setSepetId(int sepetId) { this.sepetId = sepetId; }
    
    public int getUrunId() { return urunId; }
    public void setUrunId(int urunId) { this.urunId = urunId; }
    
    public int getAdet() { return adet; }
    public void setAdet(int adet) { this.adet = adet; }
}