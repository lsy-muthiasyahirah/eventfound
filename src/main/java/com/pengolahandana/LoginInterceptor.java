package com.pengolahandana;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class LoginInterceptor implements HandlerInterceptor {
    
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession();
        
        // Cek apakah ada data 'userAktif' di dalam memori session
        if (session.getAttribute("userAktif") == null) {
            // Jika belum login, tendang (redirect) kembali ke halaman login
            response.sendRedirect("/login");
            return false; // Hentikan proses buka halaman
        }
        return true; // Jika sudah login, izinkan buka halaman
    }
}