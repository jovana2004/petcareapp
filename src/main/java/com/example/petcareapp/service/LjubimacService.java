package com.example.petcareapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.petcareapp.entity.Korisnik;
import com.example.petcareapp.entity.Ljubimac;
import com.example.petcareapp.repository.LjubimacRepository;

@Service
public class LjubimacService {
	@Autowired
	private LjubimacRepository ljubimacRepository;
	public Ljubimac sacuvajLjubimca(Ljubimac ljubimac, Korisnik korisnik) {
		ljubimac.setKorisnik(korisnik);
		return ljubimacRepository.save(ljubimac);
	}
	public List<Ljubimac> getLjubimacByKorisnik(Integer idKorisnik){
		return ljubimacRepository.findByKorisnik_IdKorisnik(idKorisnik);
	}

}
