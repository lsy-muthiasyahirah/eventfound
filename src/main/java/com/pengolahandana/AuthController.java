package com.pengolahandana;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    private LoginRepository loginRepository;

    @Autowired
    private UserProfileRepository userProfileRepository;

    @GetMapping("/register")
    public String tampilkanRegister() { return "register"; }

    @PostMapping("/register")
    public String prosesRegister(
            @RequestParam String nama, 
            @RequestParam String email, 
            @RequestParam String no_telepon, 
            @RequestParam String username, 
            @RequestParam String password) {
        
        // 1. Simpan ke tabel login terlebih dahulu
        Login loginBaru = new Login();
        loginBaru.setUsername(username);
        loginBaru.setPassword(password);
        loginRepository.save(loginBaru); // Menyimpan dan mendapatkan ID otomatis

        // 2. Simpan ke tabel user_profiles dengan memasukkan data login di atas
        UserProfile profilBaru = new UserProfile();
        profilBaru.setLogin(loginBaru); // Memasukkan Foreign Key
        profilBaru.setNama(nama);
        profilBaru.setEmail(email);
        profilBaru.setNo_telepon(no_telepon);
        userProfileRepository.save(profilBaru);

        return "redirect:/login";
    }

    @GetMapping("/login")
    public String tampilkanLogin() { return "login"; }

    @PostMapping("/login")
    public String prosesLogin(@RequestParam String username, @RequestParam String password, Model model, HttpSession session) {
        Login userAktif = loginRepository.findByUsernameAndPassword(username, password);
        
        if (userAktif != null) {
            session.setAttribute("userAktif", userAktif); // Simpan sesi
            return "redirect:/dashboard"; // Ganti dengan halaman utama Anda
        } else {
            model.addAttribute("error", "Username atau Password salah!");
            return "login";
        }
    }

    @GetMapping("/logout")
    public String prosesLogout(HttpSession session) {
        session.invalidate(); 
        return "redirect:/login";
    }
}