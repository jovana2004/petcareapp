package com.example.petcareapp.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "kategorija_aktivnosti")
public class KategorijaAktivnosti {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idKategorija;

    @Column(nullable = false, unique = true)
    private String naziv;

    private String opis;

    public KategorijaAktivnosti() {
    }

    public Integer getIdKategorija() {
        return idKategorija;
    }

    public void setIdKategorija(Integer idKategorija) {
        this.idKategorija = idKategorija;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }
}