package com.example.petcareapp.service;

import java.util.Date;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.petcareapp.entity.Korisnik;
import com.example.petcareapp.entity.Uloga;
import com.example.petcareapp.repository.KorisnikRepository;
import com.example.petcareapp.repository.UlogaRepository;

@Service
public class KorisnikService {
	@Autowired
	private KorisnikRepository korisnikRepository;
	@Autowired
	private UlogaRepository ulogaRepository;

	public Korisnik sacuvajKorisnika(Korisnik korisnik) {
		korisnik.setDatumRegistracije(new Date());
		Optional<Uloga> ulogaOptional = ulogaRepository.findById(2);
		if (ulogaOptional.isPresent()) {
			korisnik.setUloga(ulogaOptional.get());
		}
		return korisnikRepository.save(korisnik);
	}
	public boolean postojiKorisnickoIme(String korisnickoIme) {
		return korisnikRepository.findByKorisnickoIme(korisnickoIme).isPresent();
		}
	public boolean postojiEmail(String email) {
		return korisnikRepository.findByEmail(email).isPresent();
	}
	public Korisnik prijava(String korisnickoIme,String lozinka) {
		return korisnikRepository.findByKorisnickoImeAndLozinka(korisnickoIme, lozinka).orElse(null);
	}

}
