package com.dco.repository;

import com.dco.entity.Addressess;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressessRepository extends JpaRepository<Addressess,Integer> {
}
