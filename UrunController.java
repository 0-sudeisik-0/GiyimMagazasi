package com.sudeisik.eticret;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@Controller
public class UrunController {

    @Autowired
    private UrunRepository urunRepository;
    
    @Autowired
    private FavoriRepository favoriRepository;
    
    @Autowired
    private SepetRepository sepetRepository;

    @GetMapping("/")
    public String anaSayfa(Model model) {
        
        model.addAttribute("urunler", urunRepository.findAll());
        return "index"; 
        
    }
    @GetMapping("/urun/{id}")
    public String urunDetay(@PathVariable("id") Long id, Model model) {
        
        Urun urun = urunRepository.findById(id).orElse(null);
        model.addAttribute("urun", urun);
        return "urun-detay"; 
    }
        
    @PostMapping("/favori-ekle")
    public String favoriEkle(@RequestParam("urunId") int urunId) {
        
        Urun urun = urunRepository.findById((long) urunId).orElse(null);
        
        if (urun != null) {
            Favori favori = new Favori();
            
            favori.setUrun(urun);
            favoriRepository.save(favori);
        }
        
        return "redirect:/";
    }
    
    @GetMapping("/favoriler")
    public String favorileriListele(Model model) {
        
        List<Favori> favoriListesi = favoriRepository.findAll();               
        model.addAttribute("favoriler", favoriListesi);
        
        return "favoriler"; 
    }
    
    @PostMapping("/sepet-ekle")
    public String sepetEkle(@RequestParam("urunId") int urunId) {
        
        Sepet yeniUrun = new Sepet();        
        
        yeniUrun.setUrunId(urunId);
                
        yeniUrun.setAdet(1);
                
        sepetRepository.save(yeniUrun);
                
        return "redirect:/";
    }
    
    @GetMapping("/sepetim")
    public String sepetim(Model model) {
        
        List<Sepet> sepetListesi = sepetRepository.findAll();
        
        
        model.addAttribute("sepetListesi", sepetListesi);
        model.addAttribute("toplamFiyat", 0); 
        
        return "sepetim";
    }
}