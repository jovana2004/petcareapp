package com.example.petcareapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.petcareapp.entity.Korisnik;
import com.example.petcareapp.service.KorisnikService;

@Controller
public class KorisnikController {
	@Autowired
	private KorisnikService korisnikService;
	@GetMapping("/registracija")
	public String prikaziFormuZaRegistraciju(Model model) {
		model.addAttribute("korisnik",new Korisnik());
		return "registracija";
	}
	@PostMapping("/registracija")
	public String registrujKorisnika(Korisnik korisnik,Model model) {
		if(korisnikService.postojiKorisnickoIme(korisnik.getKorisnickoIme())) {
			model.addAttribute("Greska","Korisnicko ime vec postoji");
			return "registracija";
		}
		if(korisnikService.postojiEmail(korisnik.getEmail())) {
			model.addAttribute("Greska","Email vec postoji");
			return "registracija";
		}
		korisnikService.sacuvajKorisnika(korisnik);
		model.addAttribute("poruka","Uspjesna registracijaa");
		model.addAttribute("korisnik",new Korisnik());
		return "registracija";
	}
}
