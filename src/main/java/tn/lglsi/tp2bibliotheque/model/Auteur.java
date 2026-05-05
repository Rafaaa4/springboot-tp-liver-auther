package tn.lglsi.tp2bibliotheque.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

@Entity
public class Auteur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private int points;

    @ManyToMany(mappedBy = "auteurs")
    private Set<Livre> livres = new LinkedHashSet<>();

    public Auteur() {
    }

    public Auteur(String nom) {
        this.nom = nom;
        this.points = 0;
    }

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public Set<Livre> getLivres() {
        return livres;
    }

    public void addLivre(Livre livre) {
        if (livres.add(livre)) {
            livre.getAuteurs().add(this);
        }
    }

    public void removeLivre(Livre livre) {
        if (livres.remove(livre)) {
            livre.getAuteurs().remove(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Auteur auteur)) {
            return false;
        }
        return id != null && Objects.equals(id, auteur.id);
    }

    @Override
    public int hashCode() {
        return 31;
    }
}
