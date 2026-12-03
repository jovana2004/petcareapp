package com.example.petcareapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.petcareapp.entity.Uloga;

public interface UlogaRepository extends JpaRepository<Uloga,Integer> {

}
