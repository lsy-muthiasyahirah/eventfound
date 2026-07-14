package com.pengolahandana;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/patungan")
public class PatunganController {

    @Autowired private DanaRepository danaRepository;
    @Autowired private PatunganRepository patunganRepository;
    @Autowired private PengeluaranRepository pengeluaranRepository;

    private void updateKeuangan(Dana acara) {
        List<Patungan> listPatungan = patunganRepository.findByDanaId(acara.getId());
        long terkumpul = listPatungan.stream()
                .filter(p -> "Lunas".equalsIgnoreCase(p.getStatusPembayaran()))
                .mapToLong(Patungan::getNominalPatungan).sum();

        List<Pengeluaran> listKeluar = pengeluaranRepository.findByDanaId(acara.getId());
        long totalKeluar = listKeluar.stream().mapToLong(Pengeluaran::getHarga).sum();

        acara.setSisaDana(terkumpul - totalKeluar);
        acara.setStatusDana(terkumpul >= acara.getDanaDibutuhkan() ? "Sudah Tersedia" : "Harus Patungan");
        danaRepository.save(acara);
    }

    @GetMapping("/{id}")
    public String tampilkanPatungan(@PathVariable Integer id, Model model) {
        Dana acara = danaRepository.findById(id).orElseThrow();
        List<Patungan> listAnggota = patunganRepository.findByDanaId(id);
        
        long totalTerkumpul = listAnggota.stream()
            .filter(p -> "Lunas".equalsIgnoreCase(p.getStatusPembayaran()))
            .mapToLong(Patungan::getNominalPatungan).sum();

        model.addAttribute("acara", acara);
        model.addAttribute("listAnggota", listAnggota);
        model.addAttribute("totalTerkumpul", totalTerkumpul);
        model.addAttribute("anggotaBaru", new Patungan());
        return "form-patungan";
    }

    @PostMapping("/{id}/tambah")
    public String tambahAnggotaPatungan(@PathVariable Integer id, @ModelAttribute Patungan anggota) {
        Dana acara = danaRepository.findById(id).orElseThrow();
        if (acara.getIsSelesai()) return "redirect:/dashboard"; // CEK KUNCI

        anggota.setId(null);
        anggota.setDana(acara);
        patunganRepository.save(anggota);
        updateKeuangan(acara); 
        
        return "redirect:/patungan/" + id;
    }

    @GetMapping("/{idAcara}/lunas/{idPatungan}")
    public String tandaiLunas(@PathVariable Integer idAcara, @PathVariable Integer idPatungan) {
        Dana acara = danaRepository.findById(idAcara).orElseThrow();
        if (acara.getIsSelesai()) return "redirect:/dashboard"; // CEK KUNCI

        Patungan anggota = patunganRepository.findById(idPatungan).orElseThrow();
        anggota.setStatusPembayaran("Lunas");
        patunganRepository.save(anggota);
        updateKeuangan(acara); 
        
        return "redirect:/patungan/" + idAcara;
    }
}