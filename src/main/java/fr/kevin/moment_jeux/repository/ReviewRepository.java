package fr.kevin.moment_jeux.repository;

import fr.kevin.moment_jeux.DTO.FooterGameDTO;
import fr.kevin.moment_jeux.entity.Game;
import fr.kevin.moment_jeux.entity.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    Page<Review> findAllByGameAndModeratorIsNotNull(Game game, Pageable pageable);

    Page<Review> findByModeratorIsNotNullOrGamerNickname(String nickname, Pageable pageable);

    Page<Review> findByModeratorIsNotNull(Pageable pageable);

    Page<Review> findByModeratorIsNull(Pageable pageable);

    Page<Review> findAllByGamerNickname(String nickname, Pageable pageable);

    Page<Review> findByModeratorIsNotNullAndGamerNickname(String nickname, Pageable pageable);

    /**
     * Les jeux qui ont le plus d'avis modérés (ceux visibles sur la fiche du jeu).
     * À égalité, tri par nom pour garder un résultat stable.
     */
    @Query("""
        SELECT new fr.kevin.moment_jeux.DTO.FooterGameDTO(g.name, g.slug, COUNT(r))
        FROM Review r JOIN r.game g
        WHERE r.moderator IS NOT NULL
        GROUP BY g.id, g.name, g.slug
        ORDER BY COUNT(r) DESC, g.name ASC
        """)
    List<FooterGameDTO> findMostReviewedGames(Pageable pageable);

    /**
     * Les avis modérés les mieux notés. À égalité : le plus récent, puis l'id, pour un résultat stable.
     */
    List<Review> findTop3ByModeratorIsNotNullOrderByRatingDescCreatedAtDescIdDesc();
}