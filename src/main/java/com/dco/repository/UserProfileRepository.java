package com.dco.repository;

import com.dco.entity.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserProfileRepository extends JpaRepository<UserProfile, Integer> {

    public UserProfile findByPhone(String phone);

    public UserProfile findByEmail(String email);

   // public UserProfile findByPan_Card(String panCard);

}
