package com.example.petcareapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.petcareapp.entity.Aktivnost;
import com.example.petcareapp.entity.KategorijaAktivnosti;
import com.example.petcareapp.entity.Korisnik;
import com.example.petcareapp.entity.Ljubimac;
import com.example.petcareapp.repository.KategorijaAktivnostiRepository;
import com.example.petcareapp.repository.LjubimacRepository;
import com.example.petcareapp.service.AktivnostService;

import jakarta.servlet.http.HttpSession;

@Controller
public class AktivnostController {

    @Autowired
    private AktivnostService aktivnostService;

    @Autowired
    private LjubimacRepository ljubimacRepository;

    @Autowired
    private KategorijaAktivnostiRepository kategorijaAktivnostiRepository;

    // FORM
    @GetMapping("/dodajAktivnost/{idLjubimac}")
    public String formaZaDodavanjeAktivnosti(@PathVariable Integer idLjubimac,
                                             Model model,
                                             HttpSession session) {

        Korisnik korisnik = (Korisnik) session.getAttribute("ulogovaniKorisnik");

        if (korisnik == null) {
            return "redirect:/login";
        }

        Optional<Ljubimac> ljubimacOptional = ljubimacRepository.findById(idLjubimac);
        if (ljubimacOptional.isEmpty()) {
            return "redirect:/mojiLjubimci";
        }

        List<KategorijaAktivnosti> kategorije = kategorijaAktivnostiRepository.findAll();

        model.addAttribute("ljubimac", ljubimacOptional.get()); // 🔥 OBAVEZNO
        model.addAttribute("kategorije", kategorije);           // 🔥 OBAVEZNO
        model.addAttribute("aktivnost", new Aktivnost());

        return "dodajAktivnost";
    }

    // SAVE
    @PostMapping("/sacuvajAktivnost/{idLjubimac}")
    public String sacuvajAktivnost(@PathVariable Integer idLjubimac,
                                   @RequestParam Integer idKategorija,
                                   Aktivnost aktivnost,
                                   HttpSession session) {

        Korisnik korisnik = (Korisnik) session.getAttribute("ulogovaniKorisnik");

        if (korisnik == null) {
            return "redirect:/login";
        }

        Optional<Ljubimac> ljubimacOptional = ljubimacRepository.findById(idLjubimac);
        Optional<KategorijaAktivnosti> kategorijaOptional =
                kategorijaAktivnostiRepository.findById(idKategorija);

        if (ljubimacOptional.isEmpty() || kategorijaOptional.isEmpty()) {
            return "redirect:/mojiLjubimci";
        }

        aktivnost.setLjubimac(ljubimacOptional.get());
        aktivnost.setKategorijaAktivnosti(kategorijaOptional.get());

        aktivnostService.sacuvajAktivnost(aktivnost);

        return "redirect:/aktivnosti/" + idLjubimac;
    }

    // LISTA
    @GetMapping("/aktivnosti/{idLjubimac}")
    public String prikazAktivnosti(@PathVariable Integer idLjubimac,
                                   Model model,
                                   HttpSession session) {

        Korisnik korisnik = (Korisnik) session.getAttribute("ulogovaniKorisnik");

        if (korisnik == null) {
            return "redirect:/login";
        }

        Optional<Ljubimac> ljubimacOptional = ljubimacRepository.findById(idLjubimac);
        if (ljubimacOptional.isEmpty()) {
            return "redirect:/mojiLjubimci";
        }

        List<Aktivnost> aktivnosti = aktivnostService.getAktivnostiZaLjubimca(idLjubimac);

        model.addAttribute("ljubimac", ljubimacOptional.get());
        model.addAttribute("aktivnosti", aktivnosti);

        return "aktivnostiLjubimca";
    }
}