package com.pengolahandana;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
interface LoginRepository extends JpaRepository<Login, Integer> {
    Login findByUsernameAndPassword(String username, String password);
}

@Repository
interface UserProfileRepository extends JpaRepository<UserProfile, Integer> {
    // BARIS INI YANG MENYELESAIKAN ERROR DI PROFILE CONTROLLER
    UserProfile findByLoginId(Integer loginId);
}

@Repository
interface DanaRepository extends JpaRepository<Dana, Integer> {
    List<Dana> findByLoginId(Integer loginId); 
}

@Repository
interface PatunganRepository extends JpaRepository<Patungan, Integer> {
    List<Patungan> findByDanaId(Integer danaId);
}

@Repository
interface PengeluaranRepository extends JpaRepository<Pengeluaran, Integer> {
    List<Pengeluaran> findByDanaId(Integer danaId);
}