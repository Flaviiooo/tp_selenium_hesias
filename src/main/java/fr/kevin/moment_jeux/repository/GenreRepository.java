package fr.kevin.moment_jeux.repository;

import fr.kevin.moment_jeux.DTO.FooterGenreDTO;
import fr.kevin.moment_jeux.entity.Genre;
import fr.kevin.moment_jeux.repository.interfaces.EntityNomenclatureRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GenreRepository extends
        JpaRepository<Genre, Long>,
        EntityNomenclatureRepository<Genre>
{

    /**
     * Les genres qui regroupent le plus de jeux. À égalité, tri par nom pour garder un résultat stable.
     */
    @Query("""
        SELECT new fr.kevin.moment_jeux.DTO.FooterGenreDTO(ge.name, ge.slug, COUNT(g))
        FROM Game g JOIN g.genre ge
        GROUP BY ge.id, ge.name, ge.slug
        ORDER BY COUNT(g) DESC, ge.name ASC
        """)
    List<FooterGenreDTO> findGenresWithMostGames(Pageable pageable);

}
