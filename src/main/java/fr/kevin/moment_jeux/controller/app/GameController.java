package fr.kevin.moment_jeux.controller.app;

import fr.kevin.moment_jeux.DTO.GameDTO;
import fr.kevin.moment_jeux.DTO.GameSearchResultDTO;
import fr.kevin.moment_jeux.DTO.ReviewDTO;
import fr.kevin.moment_jeux.entity.Game;
import fr.kevin.moment_jeux.entity.Genre;
import fr.kevin.moment_jeux.mapping.UrlRoute;
import fr.kevin.moment_jeux.service.*;
import fr.kevin.moment_jeux.utils.FileUploadService;
import fr.kevin.moment_jeux.utils.FlashMessage;
import fr.kevin.moment_jeux.utils.FlashMessageBuilder;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.util.List;

@Controller
@AllArgsConstructor
public class GameController {

    private GameService gameService;

    private ReviewService reviewService;

    private GenreService genreService;

    private ClassificationService classificationService;

    private BusinessModelService businessModelService;

    private PublisherService publisherService;

    private PlatformService platformService;

    private FlashMessageBuilder flashMessageBuilder;

    private FileUploadService fileUploadService;

    @GetMapping(UrlRoute.URL_GAME)
    public ModelAndView index(
            ModelAndView mav,
            @RequestParam(required = false) String genre,
            @PageableDefault(
                size = 6, // nb Element par page
                sort = { "publishedAt" }, // order by
                direction = Sort.Direction.DESC
            ) Pageable pageable
    ) {
        mav.setViewName("game/index");
        if (genre != null && !genre.isBlank()) {
            // Filtre par genre : /jeu?genre=fps (utilisé par les liens du footer)
            Genre selectedGenre = genreService.findBySlug(genre);
            mav.addObject("selectedGenre", selectedGenre);
            mav.addObject("pageGames", gameService.findAllByGenre(selectedGenre, pageable));
        } else {
            mav.addObject("pageGames", gameService.findAll(pageable));
        }
        return mav;
    }

    /**
     * Barre de recherche : renvoie au maximum 5 jeux (JSON) dont le nom ou le genre contient "q".
     */
    @GetMapping(UrlRoute.URL_GAME_SEARCH)
    @ResponseBody
    public List<GameSearchResultDTO> search(@RequestParam(defaultValue = "") String q) {
        return gameService.search(q);
    }

    @GetMapping(UrlRoute.URL_GAME_SLUG)
    public ModelAndView show(
        @PathVariable String slug,
        ModelAndView mav,
        Principal principal,
        @ModelAttribute("flashMessage") FlashMessage flashMessage,
        @PageableDefault(
            size = 6, // nb Element par page
            sort = { "createdAt" }, // order by
            direction = Sort.Direction.DESC
        ) Pageable pageable
    ) {
        if (principal != null) {
            mav.addObject("reviewDto", new ReviewDTO());
        }
        mav.addObject("flashMessage", flashMessage);
        return gameShow(mav, slug, pageable);
    }

    @PostMapping(UrlRoute.URL_GAME_SLUG)
    public ModelAndView show(
            @PathVariable String slug,
            ModelAndView mav,
            Principal principal,
            @Valid @ModelAttribute("reviewDto") ReviewDTO reviewDTO,
            BindingResult result,
            RedirectAttributes redirectAttributes,
            @PageableDefault(
                size = 6, // nb Element par page
                sort = { "createdAt" }, // order by
                direction = Sort.Direction.DESC
            ) Pageable pageable
    ) {
        if (result.hasErrors()) {
            // On réaffiche la fiche du jeu avec le formulaire ouvert pour que les erreurs soient visibles
            mav.addObject("reviewFormOpen", true);
            return gameShow(mav, slug, pageable);
        }
        reviewService.createReview(
            reviewDTO,
            gameService.findBySlug(slug),
            principal.getName()
        );
        redirectAttributes.addFlashAttribute(
            "flashMessage",
            flashMessageBuilder.createSuccessFlashMessage("Votre commentaire a bien été enregistré, il est actuellement en attente de modération !")
        );
        mav.setViewName("redirect:" + UrlRoute.URL_GAME + "/" + slug);
        return mav;
    }

    private ModelAndView gameShow(ModelAndView mav, String slug, Pageable pageable) {
        mav.setViewName("game/show");
        Game game = gameService.findBySlug(slug);
        mav.addObject("game", game);
        mav.addObject("pageReviews", reviewService.findAllByGame(game, pageable));
        return mav;
    }

    @GetMapping(UrlRoute.URL_GAME_NEW)
    public ModelAndView create(ModelAndView mav) {
        mav.addObject("gameDto", new GameDTO());
        return gameForm(mav);
    }

    @PostMapping(UrlRoute.URL_GAME_NEW)
    public ModelAndView create(
            ModelAndView mav,
            @Valid @ModelAttribute("gameDto") GameDTO gameDTO,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes,
            Principal principal
    ) {
        if (bindingResult.hasErrors()) {
            // On réaffiche le formulaire avec les erreurs : il faut recharger les listes déroulantes
            return gameForm(mav);
        }

        redirectAttributes.addFlashAttribute(
                "flashMessage",
                flashMessageBuilder.createSuccessFlashMessage("Jeu créé avec succès !")
        );
        mav.setViewName("redirect:" + UrlRoute.URL_GAME + "/" + gameService.create(gameDTO, principal.getName()).getSlug());
        return mav;
    }

    private ModelAndView gameForm(ModelAndView mav) {
        mav.setViewName("game/new");
        mav.addObject("genres", genreService.findAllSorted());
        mav.addObject("classifications", classificationService.findAllSorted());
        mav.addObject("businessModels", businessModelService.findAllSorted());
        mav.addObject("publishers", publisherService.findAllSorted());
        mav.addObject("platforms", platformService.findAllSorted());
        return mav;
    }

    @GetMapping(UrlRoute.URL_GAME_UPLOAD_IMAGE_PATH)
    public ModelAndView uploadImage(
            ModelAndView mav,
            @PathVariable String slug
    ) {
        mav.setViewName("game/upload-image");
        return mav;
    }

    @PostMapping(UrlRoute.URL_GAME_UPLOAD_IMAGE_PATH)
    public ModelAndView uploadImage(
        ModelAndView mav,
        @RequestParam("file") MultipartFile file,
        @PathVariable String slug,
        RedirectAttributes redirectAttributes
    ) {
        String fileName = fileUploadService.uploadFile(file, "game", slug);
        if (fileName.contains("erreur")) {
            redirectAttributes.addFlashAttribute(
                "flashMessage",
                flashMessageBuilder.createDangerFlashMessage(fileName)
            );
            mav.setViewName("game/upload-image");
            return mav;
        }
        gameService.saveImageToGame(fileName, slug);
        redirectAttributes.addFlashAttribute(
            "flashMessage",
            flashMessageBuilder.createSuccessFlashMessage("Image téléversée avec succès !")
        );
        mav.setViewName("redirect:" + UrlRoute.URL_GAME + "/" + slug);
        return mav;
    }
}