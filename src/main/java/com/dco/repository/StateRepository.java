package com.dco.repository;

import com.dco.entity.State;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface StateRepository extends JpaRepository<State, Integer> {

    @Query("from State where stateName = :c ")
    State findByStateName(@Param("c") String c);

}
