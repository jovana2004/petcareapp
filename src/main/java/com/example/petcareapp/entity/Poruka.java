package com.example.petcareapp.entity;

import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "poruka")
public class Poruka {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPoruka;

    @Column(nullable = false, length = 1000)
    private String sadrzaj;

    @Temporal(TemporalType.TIMESTAMP)
    private Date datumVrijeme;

    @ManyToOne
    @JoinColumn(name = "posiljalac_id", nullable = false)
    private Korisnik posiljalac;

    @ManyToOne
    @JoinColumn(name = "primalac_id", nullable = false)
    private Korisnik primalac;

    public Poruka() {
    }

    public Integer getIdPoruka() {
        return idPoruka;
    }

    public void setIdPoruka(Integer idPoruka) {
        this.idPoruka = idPoruka;
    }

    public String getSadrzaj() {
        return sadrzaj;
    }

    public void setSadrzaj(String sadrzaj) {
        this.sadrzaj = sadrzaj;
    }

    public Date getDatumVrijeme() {
        return datumVrijeme;
    }

    public void setDatumVrijeme(Date datumVrijeme) {
        this.datumVrijeme = datumVrijeme;
    }

    public Korisnik getPosiljalac() {
        return posiljalac;
    }

    public void setPosiljalac(Korisnik posiljalac) {
        this.posiljalac = posiljalac;
    }

    public Korisnik getPrimalac() {
        return primalac;
    }

    public void setPrimalac(Korisnik primalac) {
        this.primalac = primalac;
    }
}