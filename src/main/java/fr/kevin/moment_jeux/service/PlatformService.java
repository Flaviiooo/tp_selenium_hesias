package fr.kevin.moment_jeux.service;

import fr.kevin.moment_jeux.entity.Platform;
import fr.kevin.moment_jeux.repository.PlatformRepository;
import fr.kevin.moment_jeux.service.interfaces.DAOEntityInterface;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class PlatformService implements
        DAOEntityInterface<Platform>
{

    private PlatformRepository platformRepository;

    @Override
    public List<Platform> findAll() {
        return platformRepository.findAll();
    }

    @Override
    public List<Platform> findAllSorted() {
        return platformRepository.findAllByOrderByNameAsc();
    }

    public Platform findBySlug(String slug) {
        return platformRepository.findBySlug(slug)
                .orElseThrow(EntityNotFoundException::new);
    }

    @Override
    public Platform findById(Long id) {
        return platformRepository.findById(id)
                .orElseThrow(EntityNotFoundException::new);
    }
}
