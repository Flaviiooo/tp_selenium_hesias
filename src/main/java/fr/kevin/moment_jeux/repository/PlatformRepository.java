package fr.kevin.moment_jeux.repository;

import fr.kevin.moment_jeux.entity.Platform;
import fr.kevin.moment_jeux.repository.interfaces.EntityNomenclatureRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlatformRepository extends
        JpaRepository<Platform, Long>,
        EntityNomenclatureRepository<Platform>
{

}