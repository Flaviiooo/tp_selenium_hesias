package fr.kevin.moment_jeux.repository;

import fr.kevin.moment_jeux.entity.BusinessModel;
import fr.kevin.moment_jeux.repository.interfaces.EntityNomenclatureRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BusinessModelRepository extends
        JpaRepository<BusinessModel, Long>,
        EntityNomenclatureRepository<BusinessModel> {

}