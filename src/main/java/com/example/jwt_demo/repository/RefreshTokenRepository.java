package com.example.jwt_demo.repository;

// import com.example.jwt_demo.model.RefreshToken;
// import org.springframework.data.jpa.repository.JpaRepository;
// import java.util.Optional;

// @Repository
// public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
//     Optional<RefreshToken> findByToken(String token);
// }

import com.example.jwt_demo.model.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    Optional<RefreshToken> findByToken(String token);
}