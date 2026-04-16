package com.sudeisik.eticret;

import jakarta.persistence.*;

@Entity
@Table(name = "urunler")
public class Urun {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "urun_id")
    private Long urunId;

    @Column(name = "urun_ad")
    private String urunAd;

    private Double fiyat;
    private String renk;

    @Column(name = "stok_miktari")
    private Integer stokMiktari;

    @Column(name = "manken_boy")
    private Integer mankenBoy;

    @Column(name = "manken_kilo")
    private Integer mankenKilo;

    @Column(name = "manken_beden")
    private String mankenBeden;

    @Column(name = "ayakkabi_numarasi")
    private Integer ayakNumarasi;
    
    @Column(name = "gorsel")
    private String gorsel;

    
    public Long getUrunId() { return urunId; }
    public void setUrunId(Long urunId) { this.urunId = urunId; }
    public String getUrunAd() { return urunAd; }
    public void setUrunAd(String urunAd) { this.urunAd = urunAd; }
    public Double getFiyat() { return fiyat; }
    public void setFiyat(Double fiyat) { this.fiyat = fiyat; }
    public String getRenk() { return renk; }
    public void setRenk(String renk) { this.renk = renk; }
    public Integer getStokMiktari() { return stokMiktari; }
    public void setStokMiktari(Integer stokMiktari) { this.stokMiktari = stokMiktari; }
    public Integer getMankenBoy() { return mankenBoy; }
    public void setMankenBoy(Integer mankenBoy) { this.mankenBoy = mankenBoy; }
    public Integer getMankenKilo() { return mankenKilo; }
    public void setMankenKilo(Integer mankenKilo) { this.mankenKilo = mankenKilo; }
    public String getMankenBeden() { return mankenBeden; }
    public void setMankenBeden(String mankenBeden) { this.mankenBeden = mankenBeden; }
    public Integer getAyakNumarasi() { return ayakNumarasi; }
    public void setAyakNumarasi(Integer ayakNumarasi) { this.ayakNumarasi = ayakNumarasi; }
    public String getGorsel() { return gorsel; }
    public void setGorsel(String gorsel) { this.gorsel = gorsel; }
       
}