package fr.kevin.moment_jeux.repository.specification;

import fr.kevin.moment_jeux.entity.BusinessModel;
import fr.kevin.moment_jeux.entity.Classification;
import fr.kevin.moment_jeux.entity.Game;
import fr.kevin.moment_jeux.entity.Genre;
import fr.kevin.moment_jeux.entity.Platform;
import fr.kevin.moment_jeux.entity.Publisher;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;

/**
 * Critères de filtre de la liste des jeux. Ils se combinent entre eux (Specification.allOf).
 */
public final class GameSpecification {

    private GameSpecification() {
    }

    public static Specification<Game> hasGenre(Genre genre) {
        return (root, query, cb) -> cb.equal(root.get("genre"), genre);
    }

    public static Specification<Game> hasPublisher(Publisher publisher) {
        return (root, query, cb) -> cb.equal(root.get("publisher"), publisher);
    }

    /**
     * "MEMBER OF" génère une sous-requête : pas de jointure, donc pas de doublons ni de DISTINCT à gérer.
     */
    public static Specification<Game> hasPlatform(Platform platform) {
        return (root, query, cb) -> cb.isMember(platform, root.<List<Platform>>get("platforms"));
    }

    public static Specification<Game> hasBusinessModel(BusinessModel businessModel) {
        return (root, query, cb) -> cb.equal(root.get("businessModel"), businessModel);
    }

    public static Specification<Game> hasClassification(Classification classification) {
        return (root, query, cb) -> cb.equal(root.get("classification"), classification);
    }

}
