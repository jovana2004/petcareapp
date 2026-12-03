package com.example.petcareapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.petcareapp.entity.Aktivnost;

public interface AktivnostRepository extends JpaRepository<Aktivnost,Integer> {
	List<Aktivnost> findByLjubimac_IdLjubimac(Integer idLjubimac);
	List<Aktivnost> findByKategorijaAktivnosti_IdKategorija(Integer idKategorija);
}
