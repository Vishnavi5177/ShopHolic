package com.kodNest.student.respository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.kodNest.student.entity.JWTToken;

public interface JWTTokenRepository extends JpaRepository<JWTToken, Integer> {
	@Query("SELECT t FROM JWTToken t WHERE t.user.user_id= :userId")
	JWTToken findByUserId(@Param("userId") int userId);

	Optional<JWTToken> findByToken(String token);

}
