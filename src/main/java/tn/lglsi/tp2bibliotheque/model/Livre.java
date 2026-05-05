package tn.lglsi.tp2bibliotheque.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

@Entity
public class Livre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    @Column(nullable = false, unique = true)
    private String isbn;

    @Column(nullable = false)
    private int anneeParution;

    @ManyToMany
    @JoinTable(
            name = "auteur_livre",
            joinColumns = @JoinColumn(name = "livre_id"),
            inverseJoinColumns = @JoinColumn(name = "auteur_id")
    )
    private Set<Auteur> auteurs = new LinkedHashSet<>();

    public Livre() {
    }

    public Livre(String titre, String isbn, int anneeParution) {
        this.titre = titre;
        this.isbn = isbn;
        this.anneeParution = anneeParution;
    }

    public Long getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getAnneeParution() {
        return anneeParution;
    }

    public void setAnneeParution(int anneeParution) {
        this.anneeParution = anneeParution;
    }

    public Set<Auteur> getAuteurs() {
        return auteurs;
    }

    public void addAuteur(Auteur auteur) {
        if (auteurs.add(auteur)) {
            auteur.getLivres().add(this);
        }
    }

    public void removeAuteur(Auteur auteur) {
        if (auteurs.remove(auteur)) {
            auteur.getLivres().remove(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Livre livre)) {
            return false;
        }
        return id != null && Objects.equals(id, livre.id);
    }

    @Override
    public int hashCode() {
        return 37;
    }
}
