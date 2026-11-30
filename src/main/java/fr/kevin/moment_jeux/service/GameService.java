package fr.kevin.moment_jeux.service;

import fr.kevin.moment_jeux.DTO.GameDTO;
import fr.kevin.moment_jeux.DTO.GameSearchResultDTO;
import fr.kevin.moment_jeux.entity.Game;
import fr.kevin.moment_jeux.entity.Moderator;
import fr.kevin.moment_jeux.repository.GameRepository;
import fr.kevin.moment_jeux.service.interfaces.DAOFindByIdInterface;
import fr.kevin.moment_jeux.service.interfaces.DAOFindBySlugInterface;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class GameService implements
        DAOFindByIdInterface<Game>,
        DAOFindBySlugInterface<Game>
{

    private static final int SEARCH_MIN_LENGTH = 2;
    private static final int SEARCH_MAX_RESULTS = 5;

    private GameRepository gameRepository;

    private UserService userService;

    @Override
    public Game findById(Long id) {
        return gameRepository.findById(id)
                .orElseThrow(EntityNotFoundException::new);
    }

    public Page<Game> findAll(Pageable pageable) {
        return gameRepository.findAll(pageable);
    }

    /**
     * Liste des jeux filtrée : les critères (genre, éditeur...) sont combinés dans la Specification.
     */
    public Page<Game> findAll(Specification<Game> filters, Pageable pageable) {
        return gameRepository.findAll(filters, pageable);
    }

    /**
     * Recherche pour la barre de recherche : 5 résultats maximum, à partir de 2 caractères.
     */
    public List<GameSearchResultDTO> search(String query) {
        String trimmed = query == null ? "" : query.trim();
        if (trimmed.length() < SEARCH_MIN_LENGTH) {
            return List.of();
        }
        return gameRepository.search(trimmed, PageRequest.of(0, SEARCH_MAX_RESULTS))
            .stream()
            .map(game -> new GameSearchResultDTO(game.getName(), game.getSlug(), game.getGenre().getName()))
            .toList();
    }

    @Override
    public Game findBySlug(String slug) {
        return gameRepository.findBySlug(slug)
                .orElseThrow(EntityNotFoundException::new);
    }

    public Game create(GameDTO gameDTO, String nickname) {
        Game game = new Game();
        game.setName(gameDTO.getName());
        game.setDescription(gameDTO.getDescription());
        game.setPublishedAt(LocalDate.parse(gameDTO.getPublishedAt()));
        game.setGenre(gameDTO.getGenre());
        game.setBusinessModel(gameDTO.getBusinessModel());
        game.setPublisher(gameDTO.getPublisher());
        game.setClassification(gameDTO.getClassification());
        game.setPlatforms(gameDTO.getPlatforms());
        game.setModerator((Moderator) userService.findByNickname(nickname));
        game.setImage("https://static.vecteezy.com/system/resources/previews/005/337/799/original/icon-image-not-found-free-vector.jpg");
        return gameRepository.saveAndFlush(game);
    }

    public void saveImageToGame(String fileName, String slug) {
        Game game = findBySlug(slug);
        game.setImage(fileName);
        gameRepository.flush();
    }
}
