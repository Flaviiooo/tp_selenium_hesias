package fr.kevin.moment_jeux.service;

import fr.kevin.moment_jeux.entity.BusinessModel;
import fr.kevin.moment_jeux.repository.BusinessModelRepository;
import fr.kevin.moment_jeux.service.interfaces.DAOEntityInterface;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class BusinessModelService implements
        DAOEntityInterface<BusinessModel>
{

    private BusinessModelRepository businessModelRepository;

    @Override
    public List<BusinessModel> findAll() {
        return businessModelRepository.findAll();
    }

    @Override
    public List<BusinessModel> findAllSorted() {
        return businessModelRepository.findAllByOrderByNameAsc();
    }

    public BusinessModel findBySlug(String slug) {
        return businessModelRepository.findBySlug(slug)
                .orElseThrow(EntityNotFoundException::new);
    }

    @Override
    public BusinessModel findById(Long id) {
        return businessModelRepository.findById(id)
                .orElseThrow(EntityNotFoundException::new);
    }

}
