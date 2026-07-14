package com.pengolahandana;

import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat; // IMPORT BARU
import java.time.LocalDate;

@Entity
@Table(name = "dana")
public class Dana {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id; 

    @ManyToOne 
    @JoinColumn(name = "id_pengguna") 
    private Login login;

    private String namaAcara;
    private String deskripsiAcara;
    private String sumberDana;
    private Long danaDibutuhkan; 
    private String statusDana; 
    private Long sisaDana;

    // --- PERBAIKAN FORMAT TANGGAL DI SINI ---
    @DateTimeFormat(pattern = "yyyy-MM-dd") 
    private LocalDate tanggalAcara; 
    
    @Column(columnDefinition = "boolean default false")
    private boolean isSelesai; 

    // --- GETTER & SETTER ---
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Login getLogin() { return login; }
    public void setLogin(Login login) { this.login = login; }
    
    public String getNamaAcara() { return namaAcara; }
    public void setNamaAcara(String namaAcara) { this.namaAcara = namaAcara; }
    
    public String getDeskripsiAcara() { return deskripsiAcara; }
    public void setDeskripsiAcara(String deskripsiAcara) { this.deskripsiAcara = deskripsiAcara; }
    
    public String getSumberDana() { return sumberDana; }
    public void setSumberDana(String sumberDana) { this.sumberDana = sumberDana; }
    
    public Long getDanaDibutuhkan() { return danaDibutuhkan; }
    public void setDanaDibutuhkan(Long danaDibutuhkan) { this.danaDibutuhkan = danaDibutuhkan; }
    
    public String getStatusDana() { return statusDana; }
    public void setStatusDana(String statusDana) { this.statusDana = statusDana; }
    
    public Long getSisaDana() { return sisaDana; }
    public void setSisaDana(Long sisaDana) { this.sisaDana = sisaDana; }
    
    public LocalDate getTanggalAcara() { return tanggalAcara; }
    public void setTanggalAcara(LocalDate tanggalAcara) { this.tanggalAcara = tanggalAcara; }

    public boolean getIsSelesai() { return isSelesai; }
    public void setIsSelesai(boolean isSelesai) { this.isSelesai = isSelesai; }
}