package com.dco.repository;

import com.dco.entity.VerificationToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VerificationTokenRepository extends JpaRepository<VerificationToken, Integer> {

    @Query("FROM VerificationToken WHERE user_profile_id = :id")
    public List<VerificationToken> findByUser_profile_id(@Param("id") int id);


}