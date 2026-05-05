# TP2 - Architecture MVC avec Interfaces Web Thymeleaf

Application web Spring Boot de gestion de bibliotheque avec :
- Architecture MVC (Modele, Vue, Controleur)
- Persistance JPA (MySQL)
- Interfaces web Thymeleaf
- Relation many-to-many `Auteur <-> Livre`
- Calcul automatique des points auteurs (`10 points` par livre associe)

## Prerequis
- Java 17+
- Maven 3.9+
- MySQL 8+

## Lancer le projet

```bash
mvn -s settings.xml spring-boot:run
```

## URLs utiles
- Application : `http://localhost:9090/`
- Auteurs : `http://localhost:9090/auteurs`
- Livres : `http://localhost:9090/livres`
- Associations : `http://localhost:9090/associations`
- Swagger UI : `http://localhost:9090/swagger-ui/index.html`
- OpenAPI JSON : `http://localhost:9090/v3/api-docs`

## API REST (Swagger)
- `GET /api/auteurs`
- `POST /api/auteurs`
- `GET /api/livres`
- `POST /api/livres`
- `POST /api/associations`

## Configuration MySQL
- URL par defaut : `jdbc:mysql://localhost:3306/bibliodb?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC`
- User par defaut : `root`
- Password par defaut : *(vide)*

Vous pouvez surcharger avec des variables d'environnement :
- `DB_URL`
- `DB_USER`
- `DB_PASSWORD`
```bash 
CREATE DATABASE IF NOT EXISTS bibliodb
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;
USE bibliodb;

CREATE TABLE auteur (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nom VARCHAR(255) NOT NULL,
    points INT NOT NULL DEFAULT 0,
    PRIMARY KEY (id)
) ENGINE=InnoDB;

CREATE TABLE livre (
    id BIGINT NOT NULL AUTO_INCREMENT,
    titre VARCHAR(255) NOT NULL,
    isbn VARCHAR(255) NOT NULL,
    annee_parution INT NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_livre_isbn UNIQUE (isbn)
) ENGINE=InnoDB;

CREATE TABLE auteur_livre (
    livre_id BIGINT NOT NULL,
    auteur_id BIGINT NOT NULL,
    PRIMARY KEY (livre_id, auteur_id),
    CONSTRAINT fk_auteur_livre_livre
        FOREIGN KEY (livre_id) REFERENCES livre(id)
        ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT fk_auteur_livre_auteur
        FOREIGN KEY (auteur_id) REFERENCES auteur(id)
        ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB;


```
## Structure principale
- `model` : entites `Auteur`, `Livre`
- `repository` : interfaces Spring Data JPA
- `service` : logique metier et calcul des points
- `controller` : routes MVC GET/POST
- `templates` : vues Thymeleaf
