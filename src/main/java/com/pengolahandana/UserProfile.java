package com.pengolahandana;

import jakarta.persistence.*;

@Entity
@Table(name = "user_profiles")
public class UserProfile {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Relasi One-to-One yang mengikat profil ini ke akun login tertentu
    @OneToOne
    @JoinColumn(name = "login_id", referencedColumnName = "id")
    private Login login;

    private String nama;
    private String email;
    private String no_telepon;

    // --- GETTER & SETTER WAJIB ADA ---

    public Integer getId() { 
        return id; 
    }
    
    public void setId(Integer id) { 
        this.id = id; 
    }

    public Login getLogin() { 
        return login; 
    }
    
    public void setLogin(Login login) { 
        this.login = login; 
    }

    public String getNama() { 
        return nama; 
    }
    
    public void setNama(String nama) { 
        this.nama = nama; 
    }

    public String getEmail() { 
        return email; 
    }
    
    public void setEmail(String email) { 
        this.email = email; 
    }

    public String getNo_telepon() { 
        return no_telepon; 
    }
    
    public void setNo_telepon(String no_telepon) { 
        this.no_telepon = no_telepon; 
    }
}