package tn.lglsi.tp2bibliotheque.web;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class LivreForm {

    @NotBlank(message = "L'ISBN est obligatoire")
    private String isbn;

    @NotBlank(message = "Le titre est obligatoire")
    private String titre;

    @NotNull(message = "L'annee de parution est obligatoire")
    @PositiveOrZero(message = "L'annee doit etre superieure ou egale a 0")
    private Integer anneeParution = 0;

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public Integer getAnneeParution() {
        return anneeParution;
    }

    public void setAnneeParution(Integer anneeParution) {
        this.anneeParution = anneeParution;
    }
}
