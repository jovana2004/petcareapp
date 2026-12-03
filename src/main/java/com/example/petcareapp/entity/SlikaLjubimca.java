package com.example.petcareapp.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "slika_ljubimca")
public class SlikaLjubimca {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idSlika;

    @Column(nullable = false)
    private String putanja;

    private String opis;

    @ManyToOne
    @JoinColumn(name = "idLjubimac", nullable = false)
    private Ljubimac ljubimac;

    public SlikaLjubimca() {
    }

    public Integer getIdSlika() {
        return idSlika;
    }

    public void setIdSlika(Integer idSlika) {
        this.idSlika = idSlika;
    }

    public String getPutanja() {
        return putanja;
    }

    public void setPutanja(String putanja) {
        this.putanja = putanja;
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
}