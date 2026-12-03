package com.example.petcareapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.petcareapp.entity.Korisnik;
import com.example.petcareapp.service.KorisnikService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {

	@Autowired
	private KorisnikService korisnikService;

	@GetMapping("/login")
	public String prikaziLoginStranicu() {
		return "login";
	}

	@PostMapping("/login")
	public String login(String korisnickoIme, String lozinka, Model model, HttpSession session) {
		Korisnik korisnik = korisnikService.prijava(korisnickoIme, lozinka);
		if (korisnik == null) {
			model.addAttribute("greska", "pogresno korisnicko ime ili lozinka");
			return "login";
		}
		session.setAttribute("ulogovaniKorisnik", korisnik);
		return "redirect:/profil";
	}

	@GetMapping("/profil")
	public String profil(HttpSession session, Model model) {
		Korisnik korisnik = (Korisnik) session.getAttribute("ulogovaniKorisnik");
		if (korisnik == null) {
			return "redirect:/login";
		}
		model.addAttribute("korisnik", korisnik);
		return "profil";
	}

	@GetMapping("/logout")
	public String logout(HttpServletRequest request) {
		request.getSession().invalidate();
		return "redirect:/";
	}

}
