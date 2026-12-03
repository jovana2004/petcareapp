package com.example.petcareapp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.petcareapp.entity.Korisnik;

public interface KorisnikRepository extends JpaRepository<Korisnik,Integer> {
	Optional<Korisnik> findByKorisnickoIme(String korisnickoIme);
	Optional<Korisnik> findByEmail(String email);
	Optional<Korisnik> findByKorisnickoImeAndLozinka(String korisnickoIme,String lozinka);
	
}
