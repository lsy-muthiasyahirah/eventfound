package com.pengolahandana;

import jakarta.persistence.*;

@Entity
@Table(name = "pengeluaran")
public class Pengeluaran {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_acara", nullable = false) 
    private Dana dana; 

    private String namaBarang;
    private Integer harga;

    @Lob 
    @Column(length = 16777215) // Ruang penyimpanan besar untuk foto Base64
    private String fotoBuktiBase64;

    // --- GETTER & SETTER ---
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Dana getDana() { return dana; }
    public void setDana(Dana dana) { this.dana = dana; }

    public String getNamaBarang() { return namaBarang; }
    public void setNamaBarang(String namaBarang) { this.namaBarang = namaBarang; }
    
    public Integer getHarga() { return harga; }
    public void setHarga(Integer harga) { this.harga = harga; }

    public String getFotoBuktiBase64() { return fotoBuktiBase64; }
    public void setFotoBuktiBase64(String fotoBuktiBase64) { this.fotoBuktiBase64 = fotoBuktiBase64; }
}