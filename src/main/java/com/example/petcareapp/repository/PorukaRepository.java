package com.example.petcareapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.petcareapp.entity.Poruka;

public interface PorukaRepository extends JpaRepository<Poruka,Integer> {
	List<Poruka> findByPosiljalac_IdKorisnik(Integer idKorisnik);
	List<Poruka> findByPrimalac_IdKorisnik(Integer idKorisnik);
}
