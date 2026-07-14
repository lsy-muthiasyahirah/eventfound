package com.pengolahandana;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.Base64;
import java.util.List;

@Controller
@RequestMapping("/pengeluaran")
public class PengeluaranController {

    @Autowired private DanaRepository danaRepository;
    @Autowired private PengeluaranRepository pengeluaranRepository;
    @Autowired private PatunganRepository patunganRepository; 

    @GetMapping("/{id}") 
    public String tampilkanPengeluaran(@PathVariable Integer id, Model model) {
        Dana acara = danaRepository.findById(id).orElseThrow();
        List<Pengeluaran> listPengeluaran = pengeluaranRepository.findByDanaId(id);
        List<Patungan> listPatungan = patunganRepository.findByDanaId(id);

        long totalTerkumpul = (listPatungan != null && !listPatungan.isEmpty()) ? listPatungan.stream()
                .filter(p -> "Lunas".equalsIgnoreCase(p.getStatusPembayaran()))
                .mapToLong(Patungan::getNominalPatungan).sum() : acara.getDanaDibutuhkan();
        
        long totalKeluar = listPengeluaran.stream().mapToLong(Pengeluaran::getHarga).sum();
        long sisaAkhir = totalTerkumpul - totalKeluar;

        acara.setSisaDana(sisaAkhir);
        danaRepository.save(acara);

        model.addAttribute("acara", acara);
        model.addAttribute("anggaranTerkini", totalTerkumpul); 
        model.addAttribute("listPengeluaran", listPengeluaran);
        model.addAttribute("totalKeluar", totalKeluar);
        model.addAttribute("sisaAkhir", sisaAkhir);
        model.addAttribute("pengeluaranBaru", new Pengeluaran());
        
        return "form-pengeluaran";
    }

    // --- FITUR BARU: UPLOAD FILE & CEK SELESAI ---
    @PostMapping("/{id}/tambah")
    public String tambahPengeluaran(
            @PathVariable Integer id, 
            @ModelAttribute Pengeluaran pengeluaran,
            @RequestParam("fileBukti") MultipartFile fileBukti) { 
        
        pengeluaran.setId(null); 
        Dana acara = danaRepository.findById(id).orElseThrow();
        
        // JIKA ACARA SUDAH SELESAI, TOLAK PENAMBAHAN DATA
        if (acara.getIsSelesai()) {
            return "redirect:/dashboard";
        }
        
        pengeluaran.setDana(acara); 
        
        // PROSES UPLOAD FOTO
        try {
            if (!fileBukti.isEmpty()) {
                String base64Image = Base64.getEncoder().encodeToString(fileBukti.getBytes());
                pengeluaran.setFotoBuktiBase64(base64Image);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        pengeluaranRepository.save(pengeluaran);
        return "redirect:/pengeluaran/" + id;
    }
}