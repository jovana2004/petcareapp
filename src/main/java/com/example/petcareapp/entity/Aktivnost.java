package com.example.petcareapp.entity;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name = "aktivnost")
public class Aktivnost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idAktivnost;

    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @Column(nullable=false)
    private Date datumAktivnosti;

    @Column(nullable = false)
    private Integer trajanje;

    @Column(nullable = false)
    private Boolean obavljeno;

    @Column(length = 500)
    private String opis;

    @ManyToOne
    @JoinColumn(name = "idLjubimac", nullable = false)
    private Ljubimac ljubimac;

    @ManyToOne
    @JoinColumn(name = "idKategorija", nullable = false)
    private KategorijaAktivnosti kategorijaAktivnosti;

    public Aktivnost() {
    }

    public Integer getIdAktivnost() {
        return idAktivnost;
    }

    public void setIdAktivnost(Integer idAktivnost) {
        this.idAktivnost = idAktivnost;
    }

    public Date getDatumAktivnosti() {
        return datumAktivnosti;
    }

    public void setDatumAktivnosti(Date datumAktivnosti) {
        this.datumAktivnosti = datumAktivnosti;
    }

    public Integer getTrajanje() {
        return trajanje;
    }

    public void setTrajanje(Integer trajanje) {
        this.trajanje = trajanje;
    }

    public Boolean getObavljeno() {
        return obavljeno;
    }

    public void setObavljeno(Boolean obavljeno) {
        this.obavljeno = obavljeno;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public Ljubimac getLjubimac() {
        return ljubimac;
    }

    public void setLjubimac(Ljubimac ljubimac) {
        this.ljubimac = ljubimac;
    }

    public KategorijaAktivnosti getKategorijaAktivnosti() {
        return kategorijaAktivnosti;
    }

    public void setKategorijaAktivnosti(KategorijaAktivnosti kategorijaAktivnosti) {
        this.kategorijaAktivnosti = kategorijaAktivnosti;
    }
}