package com.example.petcareapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.petcareapp.entity.Aktivnost;
import com.example.petcareapp.repository.AktivnostRepository;

@Service

public class AktivnostService {
@Autowired
private AktivnostRepository aktivnostRepository;
public Aktivnost sacuvajAktivnost(Aktivnost aktivnost) {
	return aktivnostRepository.save(aktivnost);
	}
public List<Aktivnost> getAktivnostiZaLjubimca(Integer idLjubimac){
	return aktivnostRepository.findByLjubimac_IdLjubimac(idLjubimac);
	
}
}
