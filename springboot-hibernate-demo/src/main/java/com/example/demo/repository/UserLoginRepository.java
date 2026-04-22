package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.UserLogin;

@Repository
public interface UserLoginRepository extends JpaRepository<UserLogin, Long>{

	
	@Query("SELECT u FROM UserLogin u WHERE u.loginId = :loginid AND u.password = :passcode")
    Optional<UserLogin> findUserByLoginInfo(@Param("loginid") String loginid,
            @Param("passcode") String password);
}
