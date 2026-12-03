package com.example.petcareapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.petcareapp.entity.Prijateljstvo;

public interface PrijateljstvoRepository  extends JpaRepository<Prijateljstvo,Integer>{
	List<Prijateljstvo> findByPosiljalacZahtjeva_IdKorisnik(Integer idKorisnik);
	List<Prijateljstvo> findByPrimalacZahtjeva_IdKorisnik(Integer idKorisnik);
}
