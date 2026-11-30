package fr.kevin.moment_jeux.controller.app;

import fr.kevin.moment_jeux.DTO.GameDTO;
import fr.kevin.moment_jeux.DTO.GameSearchResultDTO;
import fr.kevin.moment_jeux.DTO.ReviewDTO;
import fr.kevin.moment_jeux.entity.Game;
import fr.kevin.moment_jeux.mapping.UrlRoute;
import fr.kevin.moment_jeux.repository.specification.GameSpecification;
import fr.kevin.moment_jeux.service.*;
import fr.kevin.moment_jeux.utils.FileUploadService;
import fr.kevin.moment_jeux.utils.FlashMessage;
import fr.kevin.moment_jeux.utils.FlashMessageBuilder;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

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
            @RequestParam(required = false) String editeur,
            @RequestParam(required = false) String plateforme,
            @RequestParam(name = "modele-economique", required = false) String modeleEconomique,
            @RequestParam(required = false) String classification,
            @PageableDefault(
                size = 6, // nb Element par page
                sort = { "publishedAt" }, // order by
                direction = Sort.Direction.DESC
            ) Pageable pageable
    ) {
        mav.setViewName("game/index");
        // Les filtres se cumulent (ex. /jeu?genre=fps&classification=pegi-18)
        List<Specification<Game>> filters = new ArrayList<>();
        addFilter(mav, filters, genre, "selectedGenre", genreService::findBySlug, GameSpecification::hasGenre);
        addFilter(mav, filters, editeur, "selectedPublisher", publisherService::findBySlug, GameSpecification::hasPublisher);
        addFilter(mav, filters, plateforme, "selectedPlatform", platformService::findBySlug, GameSpecification::hasPlatform);
        addFilter(mav, filters, modeleEconomique, "selectedBusinessModel", businessModelService::findBySlug, GameSpecification::hasBusinessModel);
        addFilter(mav, filters, classification, "selectedClassification", classificationService::findBySlug, GameSpecification::hasClassification);
        mav.addObject("pageGames", gameService.findAll(Specification.allOf(filters), pageable));
        // Options des selects de filtre
        mav.addObject("classifications", classificationService.findAllSorted());
        mav.addObject("businessModels", businessModelService.findAllSorted());
        return mav;
    }

    /**
     * Ajoute un filtre à la liste des jeux si son slug est renseigné.
     *
     * @param slug          le slug passé en query param (peut être null)
     * @param attributeName le nom de l'attribut exposé à la JSP pour l'entité sélectionnée
     * @param findBySlug    retrouve l'entité (genre, éditeur...) à partir du slug
     * @param toFilter      transforme l'entité en critère de filtre sur les jeux
     */
    private <T> void addFilter(
            ModelAndView mav,
            List<Specification<Game>> filters,
            String slug,
            String attributeName,
            Function<String, T> findBySlug,
            Function<T, Specification<Game>> toFilter
    ) {
        if (slug == null || slug.isBlank()) {
            return;
        }
        T selected = findBySlug.apply(slug);
        mav.addObject(attributeName, selected);
        filters.add(toFilter.apply(selected));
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