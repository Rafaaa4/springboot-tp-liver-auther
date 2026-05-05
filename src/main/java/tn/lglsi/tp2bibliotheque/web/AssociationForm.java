package tn.lglsi.tp2bibliotheque.web;

import jakarta.validation.constraints.NotNull;

public class AssociationForm {

    @NotNull(message = "Veuillez selectionner un livre")
    private Long livreId;

    @NotNull(message = "Veuillez selectionner un auteur")
    private Long auteurId;

    public Long getLivreId() {
        return livreId;
    }

    public void setLivreId(Long livreId) {
        this.livreId = livreId;
    }

    public Long getAuteurId() {
        return auteurId;
    }

    public void setAuteurId(Long auteurId) {
        this.auteurId = auteurId;
    }
}
