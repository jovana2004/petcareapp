package com.example.petcareapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.petcareapp.entity.SlikaLjubimca;

public interface SlikaLjubimcaRepository extends JpaRepository<SlikaLjubimca,Integer> {
	List<SlikaLjubimca> findByLjubimac_IdLjubimac(Integer idLjubimac);
}
