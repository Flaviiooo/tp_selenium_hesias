package fr.kevin.moment_jeux.service;

import fr.kevin.moment_jeux.entity.Genre;
import fr.kevin.moment_jeux.repository.GenreRepository;
import fr.kevin.moment_jeux.service.interfaces.DAOEntityInterface;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class GenreService implements DAOEntityInterface<Genre> {

    private GenreRepository genreRepository;

    @Override
    public List<Genre> findAll() {
        return genreRepository.findAll();
    }

    @Override
    public List<Genre> findAllSorted() {
        return genreRepository.findAllByOrderByNameAsc();
    }

    public Genre findBySlug(String slug) {
        return genreRepository.findBySlug(slug)
                .orElseThrow(EntityNotFoundException::new);
    }

    @Override
    public Genre findById(Long id) {
        return genreRepository.findById(id)
                .orElseThrow(EntityNotFoundException::new);
    }
}
