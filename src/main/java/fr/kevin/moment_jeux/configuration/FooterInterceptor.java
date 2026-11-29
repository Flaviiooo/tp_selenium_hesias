package fr.kevin.moment_jeux.configuration;

import fr.kevin.moment_jeux.service.FooterService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
@AllArgsConstructor
public class FooterInterceptor implements HandlerInterceptor {

    private FooterService footerService;

    @Override
    public void postHandle(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull Object handler,
            ModelAndView modelAndView
    ) {
        if (modelAndView == null
                || request.getUserPrincipal() == null
                || modelAndView.getViewName() == null
                || modelAndView.getViewName().startsWith("redirect:")
        ) {
            return;
        }
        modelAndView.addObject("footerMostReviewedGames", footerService.findMostReviewedGames());
        modelAndView.addObject("footerBestRatedReviews", footerService.findBestRatedReviews());
        modelAndView.addObject("footerTopGenres", footerService.findGenresWithMostGames());
    }

}
