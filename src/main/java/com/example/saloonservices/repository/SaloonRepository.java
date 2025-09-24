package com.example.saloonservices.repository;

import com.example.saloonservices.entity.Saloon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface SaloonRepository extends JpaRepository<Saloon, Integer> {

    @Query("select s from Saloon s where s.saloonName = ?1")
    List<Saloon> searchSaloons(String saloonName);

    @Query("select s from Saloon s where s.saloonName = ?1 and s.saloonType = ?2")
    List<Saloon> searchSaloonsByNameType(String saloonName, String saloonType);
}
