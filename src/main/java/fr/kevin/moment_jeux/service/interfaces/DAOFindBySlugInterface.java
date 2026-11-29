package fr.kevin.moment_jeux.service.interfaces;

public interface DAOFindBySlugInterface<T> {

    T findBySlug(String slug);

}
