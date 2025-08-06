package com.example.JWT.Repository;

import com.example.JWT.Entity.UserDetailAuth;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.Optional;

@Repository
public interface UserAuthRepository extends JpaRepository<UserDetailAuth,Long> {
    Optional<UserDetailAuth> findByUsername(String username);
}
