package fr.kevin.moment_jeux.service;

import fr.kevin.moment_jeux.DTO.FooterGameDTO;
import fr.kevin.moment_jeux.DTO.FooterGenreDTO;
import fr.kevin.moment_jeux.entity.Review;
import fr.kevin.moment_jeux.repository.GenreRepository;
import fr.kevin.moment_jeux.repository.ReviewRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Les données affichées dans le footer (3 éléments par bloc).
 */
@Service
@AllArgsConstructor
public class FooterService {

    private static final int FOOTER_SIZE = 3;

    private ReviewRepository reviewRepository;

    private GenreRepository genreRepository;

    public List<FooterGameDTO> findMostReviewedGames() {
        return reviewRepository.findMostReviewedGames(PageRequest.of(0, FOOTER_SIZE));
    }

    public List<Review> findBestRatedReviews() {
        return reviewRepository.findTop3ByModeratorIsNotNullOrderByRatingDescCreatedAtDescIdDesc();
    }

    public List<FooterGenreDTO> findGenresWithMostGames() {
        return genreRepository.findGenresWithMostGames(PageRequest.of(0, FOOTER_SIZE));
    }

}
