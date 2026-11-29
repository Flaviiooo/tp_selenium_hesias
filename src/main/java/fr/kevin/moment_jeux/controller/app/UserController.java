package fr.kevin.moment_jeux.controller.app;

import fr.kevin.moment_jeux.entity.User;
import fr.kevin.moment_jeux.mapping.UrlRoute;
import fr.kevin.moment_jeux.service.ReviewService;
import fr.kevin.moment_jeux.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.ModelAndView;

import java.security.Principal;

@Controller
@AllArgsConstructor
public class UserController {

    private UserService userService;

    private ReviewService reviewService;

    @GetMapping(UrlRoute.URL_USER_SHOW)
    public ModelAndView show(
        ModelAndView mav,
        @PathVariable String uuid,
        @PageableDefault(
                size = 6, // nb Element par page
                sort = { "createdAt" }, // order by
                direction = Sort.Direction.DESC
        ) Pageable pageable,
        Principal principal

    ) {
        mav.setViewName("user/show");
        User user = userService.findByUuid(uuid);
        mav.addObject("user", user);
        mav.addObject("pageReviews", reviewService.findReviewsForProfile(user, principal, pageable));
        return mav;
    }

}