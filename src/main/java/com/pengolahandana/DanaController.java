package com.pengolahandana;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
public class DanaController {

    @Autowired
    private DanaRepository danaRepository;

    @GetMapping("/dashboard")
    public String tampilkanDashboard(Model model, HttpSession session) {
        Login userAktif = (Login) session.getAttribute("userAktif");
        if (userAktif == null) return "redirect:/login"; 

        List<Dana> listAcara = danaRepository.findByLoginId(userAktif.getId());
        
        model.addAttribute("listAcara", listAcara);
        model.addAttribute("username", userAktif.getUsername()); 
        return "dashboard";
    }

    // --- PERBAIKAN DI METHOD INI ---
    @GetMapping("/input-dana")
    public String tampilkanFormDana(Model model, HttpSession session) {
        Login userAktif = (Login) session.getAttribute("userAktif");
        if (userAktif == null) return "redirect:/login";

        model.addAttribute("dana", new Dana()); 
        
        // Wajib dikirim agar sidebar/header tidak error mencari nama user
        model.addAttribute("username", userAktif.getUsername()); 
        
        return "form-dana";
    }

    @PostMapping("/simpan-dana")
    public String simpanDana(@ModelAttribute("dana") Dana dana, HttpSession session) {
        Login userAktif = (Login) session.getAttribute("userAktif");
        if (userAktif == null) return "redirect:/login";

        try {
            dana.setLogin(userAktif);
            
            if ("Harus Patungan".equalsIgnoreCase(dana.getStatusDana())) {
                dana.setSisaDana(0L); 
            } else {
                dana.setSisaDana(dana.getDanaDibutuhkan()); 
            }
            
            Dana tersimpan = danaRepository.save(dana); 
            
            if ("Harus Patungan".equalsIgnoreCase(tersimpan.getStatusDana())) {
                return "redirect:/patungan/" + tersimpan.getId();
            } else {
                return "redirect:/pengeluaran/" + tersimpan.getId();
            }
        } catch (Exception e) {
            e.printStackTrace(); 
            return "redirect:/input-dana?error";
        }
    }

    @GetMapping("/dana/{id}/selesai")
    public String tandaiSelesai(@PathVariable Integer id, HttpSession session) {
        if (session.getAttribute("userAktif") == null) return "redirect:/login";
        
        Dana acara = danaRepository.findById(id).orElseThrow();
        acara.setIsSelesai(true); 
        danaRepository.save(acara);
        
        return "redirect:/dashboard";
    }
}