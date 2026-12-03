package com.example.petcareapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.petcareapp.entity.Korisnik;
import com.example.petcareapp.entity.Ljubimac;
import com.example.petcareapp.service.LjubimacService;

import jakarta.servlet.http.HttpSession;

@Controller

public class LjubimacController {
	@Autowired
	private LjubimacService ljubimacService;
	@GetMapping("/dodajLjubimca")
	public String forma(Model model,HttpSession session) {
		if(session.getAttribute("ulogovaniKorisnik")==null) {
			return "redirect:/login";
		}
		model.addAttribute("ljubimac",new Ljubimac());
		return "dodajLjubimca";
	}
	@PostMapping("/dodajLjubimca")
	public String sacuvaj(Ljubimac ljubimac,HttpSession session) {
		Korisnik korisnik=(Korisnik) session.getAttribute("ulogovaniKorisnik");
		if(korisnik==null) {
			return "redirect:/login";
		}
		ljubimacService.sacuvajLjubimca(ljubimac, korisnik);
		return "redirect:/mojiLjubimci";
	}
	@GetMapping("/mojiLjubimci")
	public String prikaz(Model model, HttpSession session) {
		Korisnik korisnik=(Korisnik) session.getAttribute("ulogovaniKorisnik");
		if(korisnik==null) {
			return "redirect:/login";
		}
		List<Ljubimac> lista=ljubimacService.getLjubimacByKorisnik(korisnik.getIdKorisnik());
		model.addAttribute("ljubimci",lista);
		return "mojiLjubimci";
	}
}
