package fr.kevin.moment_jeux.service;

import fr.kevin.moment_jeux.entity.Publisher;
import fr.kevin.moment_jeux.repository.PublisherRepository;
import fr.kevin.moment_jeux.service.interfaces.DAOEntityInterface;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class PublisherService implements
        DAOEntityInterface<Publisher>
{

    private PublisherRepository publisherRepository;

    @Override
    public List<Publisher> findAll() {
        return publisherRepository.findAll();
    }

    @Override
    public List<Publisher> findAllSorted() {
        return publisherRepository.findAllByOrderByNameAsc();
    }

    public Publisher findBySlug(String slug) {
        return publisherRepository.findBySlug(slug)
                .orElseThrow(EntityNotFoundException::new);
    }

    @Override
    public Publisher findById(Long id) {
        return publisherRepository.findById(id)
                .orElseThrow(EntityNotFoundException::new);
    }
}
