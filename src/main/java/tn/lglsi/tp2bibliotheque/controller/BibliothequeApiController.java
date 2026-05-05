package tn.lglsi.tp2bibliotheque.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import tn.lglsi.tp2bibliotheque.model.Auteur;
import tn.lglsi.tp2bibliotheque.model.Livre;
import tn.lglsi.tp2bibliotheque.service.BibliothequeService;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api")
@Tag(name = "Bibliotheque API", description = "Operations de gestion des auteurs et des livres")
public class BibliothequeApiController {

    private final BibliothequeService bibliothequeService;

    public BibliothequeApiController(BibliothequeService bibliothequeService) {
        this.bibliothequeService = bibliothequeService;
    }

    @GetMapping("/auteurs")
    @Operation(summary = "Lister les auteurs")
    public List<AuteurResponse> listerAuteurs() {
        return bibliothequeService.listerAuteurs()
                .stream()
                .map(BibliothequeApiController::toAuteurResponse)
                .toList();
    }

    @PostMapping("/auteurs")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Creer un auteur")
    public AuteurResponse creerAuteur(@Valid @RequestBody CreateAuteurRequest request) {
        Auteur auteur = bibliothequeService.creerAuteur(request.nom());
        return toAuteurResponse(auteur);
    }

    @GetMapping("/livres")
    @Operation(summary = "Lister les livres")
    public List<LivreResponse> listerLivres() {
        return bibliothequeService.listerLivres()
                .stream()
                .map(BibliothequeApiController::toLivreResponse)
                .toList();
    }

    @PostMapping("/livres")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Creer un livre")
    public LivreResponse creerLivre(@Valid @RequestBody CreateLivreRequest request) {
        Livre livre = bibliothequeService.creerLivre(
                request.titre(),
                request.isbn(),
                request.anneeParution()
        );
        return toLivreResponse(livre);
    }

    @PostMapping("/associations")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Associer un auteur a un livre")
    public void associerAuteurAuLivre(@Valid @RequestBody CreateAssociationRequest request) {
        bibliothequeService.associerAuteurAuLivre(request.livreId(), request.auteurId());
    }

    private static AuteurResponse toAuteurResponse(Auteur auteur) {
        Set<Long> livreIds = new LinkedHashSet<>();
        for (Livre livre : auteur.getLivres()) {
            if (livre.getId() != null) {
                livreIds.add(livre.getId());
            }
        }
        return new AuteurResponse(auteur.getId(), auteur.getNom(), auteur.getPoints(), livreIds);
    }

    private static LivreResponse toLivreResponse(Livre livre) {
        Set<Long> auteurIds = new LinkedHashSet<>();
        for (Auteur auteur : livre.getAuteurs()) {
            if (auteur.getId() != null) {
                auteurIds.add(auteur.getId());
            }
        }
        return new LivreResponse(
                livre.getId(),
                livre.getTitre(),
                livre.getIsbn(),
                livre.getAnneeParution(),
                auteurIds
        );
    }

    public record CreateAuteurRequest(
            @NotBlank(message = "Le nom est obligatoire.")
            String nom
    ) {
    }

    public record CreateLivreRequest(
            @NotBlank(message = "Le titre est obligatoire.")
            String titre,
            @NotBlank(message = "L'ISBN est obligatoire.")
            String isbn,
            @Min(value = 0, message = "L'annee de parution doit etre superieure ou egale a 0.")
            int anneeParution
    ) {
    }

    public record CreateAssociationRequest(
            @NotNull(message = "L'identifiant du livre est obligatoire.")
            @Positive(message = "L'identifiant du livre doit etre strictement positif.")
            Long livreId,
            @NotNull(message = "L'identifiant de l'auteur est obligatoire.")
            @Positive(message = "L'identifiant de l'auteur doit etre strictement positif.")
            Long auteurId
    ) {
    }

    public record AuteurResponse(
            Long id,
            String nom,
            int points,
            Set<Long> livreIds
    ) {
    }

    public record LivreResponse(
            Long id,
            String titre,
            String isbn,
            int anneeParution,
            Set<Long> auteurIds
    ) {
    }
}
