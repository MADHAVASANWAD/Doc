package com.dco.repository;

import com.dco.entity.Country;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CountryRepository extends JpaRepository<Country,Integer> {
    @Query("from Country where countryName = :c ")
     Country findByCountryName(@Param("c") String c);
}
