package com.pengolahandana;

import jakarta.persistence.*;

@Entity
@Table(name = "patungan")
public class Patungan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_acara", nullable = false)
    private Dana dana;

    private String namaAnggota;
    private Long nominalPatungan;
    private String statusPembayaran;

    // --- GETTER & SETTER ---
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Dana getDana() { return dana; }
    public void setDana(Dana dana) { this.dana = dana; }

    public String getNamaAnggota() { return namaAnggota; }
    public void setNamaAnggota(String namaAnggota) { this.namaAnggota = namaAnggota; }
    
    public Long getNominalPatungan() { return nominalPatungan; }
    public void setNominalPatungan(Long nominalPatungan) { this.nominalPatungan = nominalPatungan; }
    
    public String getStatusPembayaran() { return statusPembayaran; }
    public void setStatusPembayaran(String statusPembayaran) { this.statusPembayaran = statusPembayaran; }
    
} 