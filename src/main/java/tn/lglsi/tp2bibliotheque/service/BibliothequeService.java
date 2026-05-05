package tn.lglsi.tp2bibliotheque.service;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.lglsi.tp2bibliotheque.model.Auteur;
import tn.lglsi.tp2bibliotheque.model.Livre;
import tn.lglsi.tp2bibliotheque.repository.AuteurRepository;
import tn.lglsi.tp2bibliotheque.repository.LivreRepository;

import java.util.List;

@Service
public class BibliothequeService {

    public static final int POINTS_PAR_LIVRE = 10;

    private final AuteurRepository auteurRepository;
    private final LivreRepository livreRepository;

    public BibliothequeService(AuteurRepository auteurRepository, LivreRepository livreRepository) {
        this.auteurRepository = auteurRepository;
        this.livreRepository = livreRepository;
    }

    @Transactional(readOnly = true)
    public List<Auteur> listerAuteurs() {
        return auteurRepository.findAll(Sort.by(Sort.Direction.ASC, "nom"));
    }

    @Transactional(readOnly = true)
    public List<Livre> listerLivres() {
        return livreRepository.findAll(Sort.by(Sort.Direction.ASC, "titre"));
    }

    @Transactional(readOnly = true)
    public long compterAuteurs() {
        return auteurRepository.count();
    }

    @Transactional(readOnly = true)
    public long compterLivres() {
        return livreRepository.count();
    }

    @Transactional
    public Auteur creerAuteur(String nom) {
        String nomNormalise = normaliserTexteObligatoire(nom, "Le nom de l'auteur est obligatoire.");
        Auteur auteur = new Auteur(nomNormalise);
        return auteurRepository.save(auteur);
    }

    @Transactional
    public Livre creerLivre(String titre, String isbn, int anneeParution) {
        String titreNormalise = normaliserTexteObligatoire(titre, "Le titre est obligatoire.");
        String isbnNormalise = normaliserTexteObligatoire(isbn, "L'ISBN est obligatoire.");
        verifierAnneeParution(anneeParution);

        if (livreRepository.existsByIsbn(isbnNormalise)) {
            throw new IllegalArgumentException("Cet ISBN existe deja.");
        }
        Livre livre = new Livre(titreNormalise, isbnNormalise, anneeParution);
        return livreRepository.save(livre);
    }

    @Transactional
    public void associerAuteurAuLivre(Long livreId, Long auteurId) {
        Long idLivre = validerIdentifiant(livreId, "L'identifiant du livre est obligatoire.");
        Long idAuteur = validerIdentifiant(auteurId, "L'identifiant de l'auteur est obligatoire.");
        Livre livre = livreRepository.findById(idLivre)
                .orElseThrow(() -> new IllegalArgumentException("Livre introuvable: " + idLivre));
        Auteur auteur = auteurRepository.findById(idAuteur)
                .orElseThrow(() -> new IllegalArgumentException("Auteur introuvable: " + idAuteur));

        if (livre.getAuteurs().contains(auteur)) {
            throw new IllegalArgumentException("Cet auteur est deja affecte a ce livre.");
        }

        livre.addAuteur(auteur);
        recalculerPoints(auteur);
        livreRepository.save(livre);
        auteurRepository.save(auteur);
    }

    private void recalculerPoints(Auteur auteur) {
        auteur.setPoints(auteur.getLivres().size() * POINTS_PAR_LIVRE);
    }

    private static String normaliserTexteObligatoire(String texte, String messageErreur) {
        if (texte == null || texte.isBlank()) {
            throw new IllegalArgumentException(messageErreur);
        }
        return texte.trim();
    }

    private static Long validerIdentifiant(Long id, String messageErreur) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException(messageErreur);
        }
        return id;
    }

    private static void verifierAnneeParution(int anneeParution) {
        if (anneeParution < 0) {
            throw new IllegalArgumentException("L'annee de parution doit etre superieure ou egale a 0.");
        }
    }
}
