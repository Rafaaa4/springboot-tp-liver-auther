package tn.lglsi.tp2bibliotheque.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import tn.lglsi.tp2bibliotheque.service.BibliothequeService;
import tn.lglsi.tp2bibliotheque.web.AssociationForm;
import tn.lglsi.tp2bibliotheque.web.AuteurForm;
import tn.lglsi.tp2bibliotheque.web.LivreForm;

@Controller
public class BibliothequeController {

    private final BibliothequeService bibliothequeService;

    public BibliothequeController(BibliothequeService bibliothequeService) {
        this.bibliothequeService = bibliothequeService;
    }

    @GetMapping("/")
    public String accueil(Model model) {
        model.addAttribute("totalAuteurs", bibliothequeService.compterAuteurs());
        model.addAttribute("totalLivres", bibliothequeService.compterLivres());
        return "index";
    }

    @GetMapping("/auteurs")
    public String auteurs(Model model) {
        if (!model.containsAttribute("auteurForm")) {
            model.addAttribute("auteurForm", new AuteurForm());
        }
        model.addAttribute("auteurs", bibliothequeService.listerAuteurs());
        return "auteurs";
    }

    @PostMapping("/auteurs")
    public String ajouterAuteur(@Valid @ModelAttribute("auteurForm") AuteurForm auteurForm,
                                BindingResult bindingResult,
                                Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("auteurs", bibliothequeService.listerAuteurs());
            return "auteurs";
        }
        bibliothequeService.creerAuteur(auteurForm.getNom().trim());
        return "redirect:/auteurs";
    }

    @GetMapping("/livres")
    public String livres(Model model) {
        if (!model.containsAttribute("livreForm")) {
            model.addAttribute("livreForm", new LivreForm());
        }
        model.addAttribute("livres", bibliothequeService.listerLivres());
        return "livres";
    }

    @PostMapping("/livres")
    public String ajouterLivre(@Valid @ModelAttribute("livreForm") LivreForm livreForm,
                               BindingResult bindingResult,
                               Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("livres", bibliothequeService.listerLivres());
            return "livres";
        }

        try {
            bibliothequeService.creerLivre(
                    livreForm.getTitre().trim(),
                    livreForm.getIsbn().trim(),
                    livreForm.getAnneeParution()
            );
        } catch (IllegalArgumentException ex) {
            model.addAttribute("livreErreur", ex.getMessage());
            model.addAttribute("livres", bibliothequeService.listerLivres());
            return "livres";
        }

        return "redirect:/livres";
    }

    @GetMapping("/associations")
    public String associations(Model model) {
        if (!model.containsAttribute("associationForm")) {
            model.addAttribute("associationForm", new AssociationForm());
        }
        model.addAttribute("livres", bibliothequeService.listerLivres());
        model.addAttribute("auteurs", bibliothequeService.listerAuteurs());
        return "associations";
    }

    @PostMapping("/associations")
    public String associer(@Valid @ModelAttribute("associationForm") AssociationForm associationForm,
                           BindingResult bindingResult,
                           Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("livres", bibliothequeService.listerLivres());
            model.addAttribute("auteurs", bibliothequeService.listerAuteurs());
            return "associations";
        }

        try {
            bibliothequeService.associerAuteurAuLivre(
                    associationForm.getLivreId(),
                    associationForm.getAuteurId()
            );
        } catch (IllegalArgumentException ex) {
            model.addAttribute("associationErreur", ex.getMessage());
            model.addAttribute("livres", bibliothequeService.listerLivres());
            model.addAttribute("auteurs", bibliothequeService.listerAuteurs());
            return "associations";
        }

        return "redirect:/associations";
    }
}
