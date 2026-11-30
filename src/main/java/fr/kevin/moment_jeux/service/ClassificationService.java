package fr.kevin.moment_jeux.service;

import fr.kevin.moment_jeux.entity.Classification;
import fr.kevin.moment_jeux.repository.ClassificationRepository;
import fr.kevin.moment_jeux.service.interfaces.DAOEntityInterface;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
@AllArgsConstructor
public class ClassificationService implements
        DAOEntityInterface<Classification>
{

    private ClassificationRepository classificationRepository;

    @Override
    public List<Classification> findAll() {
        return classificationRepository.findAll();
    }

    public Classification findBySlug(String slug) {
        return classificationRepository.findBySlug(slug)
                .orElseThrow(EntityNotFoundException::new);
    }

    @Override
    public Classification findById(Long id) {
        return classificationRepository.findById(id)
                .orElseThrow(EntityNotFoundException::new);
    }

    @Override
    /**
     * Classifications triées par âge (PEGI 3, 7, 12, 16, 18) et non par ordre alphabétique du nom,
     * qui donnerait PEGI 12, 16, 18, 3, 7. À âge égal (ou sans âge dans le nom), tri par nom.
     */
    public List<Classification> findAllSorted() {
        return classificationRepository.findAll()
                .stream()
                .sorted(Comparator
                        .comparingInt((Classification classification) -> getAge(classification.getName()))
                        .thenComparing(Classification::getName))
                .toList();
    }

    /**
     * Extrait l'âge du nom ("PEGI 12" -> 12). Sans nombre dans le nom, la classification est placée à la fin.
     */
    private int getAge(String name) {
        String digits = name.replaceAll("\\D", "");
        return digits.isEmpty() ? Integer.MAX_VALUE : Integer.parseInt(digits);
    }
}
