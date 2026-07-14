package com.pengolahandana;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProfileController {

    @Autowired
    private UserProfileRepository userProfileRepository;

    @GetMapping("/profile")
    public String tampilkanProfil(Model model, HttpSession session) {
        // 1. Ambil data user yang sedang login dari session
        Login userAktif = (Login) session.getAttribute("userAktif");
        if (userAktif == null) {
            return "redirect:/login"; // Tendang ke login jika belum masuk
        }

        // 2. Cari data profil di database berdasarkan ID Login
        UserProfile profil = userProfileRepository.findByLoginId(userAktif.getId());

        // 3. Keamanan Ekstra: Jika entah kenapa profil kosong di database
        if (profil == null) {
            profil = new UserProfile();
            profil.setNama("Pengguna Baru");
            profil.setEmail("Belum diatur");
            profil.setNo_telepon("Belum diatur");
        }

        // 4. Kirim data ke HTML
        model.addAttribute("profil", profil);
        model.addAttribute("username", userAktif.getUsername());
        
        return "profile"; 
    }
}