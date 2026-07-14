package com.pengolahandana;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration // Wajib ada agar Spring Boot mengenali file ini sebagai file pengaturan
public class WebConfig implements WebMvcConfigurer {

    @Autowired // Wajib ada agar Spring otomatis menyambungkan file LoginInterceptor ke sini
    private LoginInterceptor loginInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(loginInterceptor)
                .addPathPatterns("/**") // Mengunci SEMUA halaman web Anda
                .excludePathPatterns(
                    "/login", 
                    "/register", 
                    "/simpan-dana", // Jika ada proses post yang tidak butuh login bisa ditaruh sini (opsional)
                    "/css/**",      // Membiarkan file CSS tetap bisa diakses tanpa login
                    "/js/**",       // Membiarkan file JS tetap bisa diakses tanpa login
                    "/images/**"    // Membiarkan gambar tetap bisa diakses
                ); 
                // Ingat, akhir dari pengaturan ini ditutup dengan titik koma (;)
    }
}