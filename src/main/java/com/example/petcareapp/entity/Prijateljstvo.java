package com.example.petcareapp.entity;

import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "prijateljstvo")
public class Prijateljstvo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPrijateljstvo;

    @ManyToOne
    @JoinColumn(name = "posiljalac_id", nullable = false)
    private Korisnik posiljalacZahtjeva;

    @ManyToOne
    @JoinColumn(name = "primalac_id", nullable = false)
    private Korisnik primalacZahtjeva;

    @Column(nullable = false)
    private String status;

    @Temporal(TemporalType.DATE)
    private Date datumZahtjeva;

    public Prijateljstvo() {
    }

    public Integer getIdPrijateljstvo() {
        return idPrijateljstvo;
    }

    public void setIdPrijateljstvo(Integer idPrijateljstvo) {
        this.idPrijateljstvo = idPrijateljstvo;
    }

    public Korisnik getPosiljalacZahtjeva() {
        return posiljalacZahtjeva;
    }

    public void setPosiljalacZahtjeva(Korisnik posiljalacZahtjeva) {
        this.posiljalacZahtjeva = posiljalacZahtjeva;
    }

    public Korisnik getPrimalacZahtjeva() {
        return primalacZahtjeva;
    }

    public void setPrimalacZahtjeva(Korisnik primalacZahtjeva) {
        this.primalacZahtjeva = primalacZahtjeva;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getDatumZahtjeva() {
        return datumZahtjeva;
    }

    public void setDatumZahtjeva(Date datumZahtjeva) {
        this.datumZahtjeva = datumZahtjeva;
    }
}