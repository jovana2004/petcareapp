package com.example.petcareapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.petcareapp.entity.Ljubimac;


public interface LjubimacRepository extends JpaRepository<Ljubimac,Integer>{
	List<Ljubimac> findByKorisnik_IdKorisnik(Integer idKorisnik);
}
