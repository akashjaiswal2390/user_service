package com.akash.userservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.akash.userservice.entity.BlacklistedToken;

public interface BlacklistedTokenRepository extends JpaRepository<BlacklistedToken,Long>{
	boolean existsByToken(String token);
}
