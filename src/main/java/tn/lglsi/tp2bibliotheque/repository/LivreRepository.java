package tn.lglsi.tp2bibliotheque.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.lglsi.tp2bibliotheque.model.Livre;

public interface LivreRepository extends JpaRepository<Livre, Long> {
    boolean existsByIsbn(String isbn);
}
