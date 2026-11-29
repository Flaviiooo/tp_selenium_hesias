package fr.kevin.moment_jeux.repository;

import fr.kevin.moment_jeux.entity.Game;
import fr.kevin.moment_jeux.entity.Genre;
import fr.kevin.moment_jeux.repository.interfaces.EntityNomenclatureRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GameRepository extends
        JpaRepository<Game, Long>,
        EntityNomenclatureRepository<Game>
{

    /**
     * Recherche les jeux dont le nom OU le genre contient le texte (insensible à la casse).
     */
    @Query("""
        SELECT g FROM Game g JOIN g.genre ge
        WHERE LOWER(g.name) LIKE LOWER(CONCAT('%', :query, '%'))
           OR LOWER(ge.name) LIKE LOWER(CONCAT('%', :query, '%'))
        ORDER BY g.name ASC
        """)
    List<Game> search(@Param("query") String query, Pageable pageable);

    Page<Game> findAllByGenre(Genre genre, Pageable pageable);

}
