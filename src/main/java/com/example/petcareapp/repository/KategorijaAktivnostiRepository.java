package com.example.petcareapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.petcareapp.entity.KategorijaAktivnosti;

public interface KategorijaAktivnostiRepository extends JpaRepository<KategorijaAktivnosti,Integer> {
	
}
