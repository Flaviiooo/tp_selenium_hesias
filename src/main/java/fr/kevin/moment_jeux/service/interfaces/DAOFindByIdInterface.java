package fr.kevin.moment_jeux.service.interfaces;

public interface DAOFindByIdInterface<T> {

    T findById(Long id);

}
