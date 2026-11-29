package fr.kevin.moment_jeux.controller;

import fr.kevin.moment_jeux.DTO.RegisterDTO;
import fr.kevin.moment_jeux.mapping.UrlRoute;
import fr.kevin.moment_jeux.service.UserService;
import fr.kevin.moment_jeux.utils.FlashMessage;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@AllArgsConstructor
public class SecurityController {

    private UserService userService;

    @GetMapping(UrlRoute.URL_LOGIN)
    public ModelAndView login(ModelAndView mav, String error) {
        if (error != null) {
            mav.addObject("error", "Identifiants sont incorrects !");
        }
        mav.setViewName("security/login");
        return mav;
    }

    @GetMapping(UrlRoute.URL_REGISTER)
    public ModelAndView login(ModelAndView mav) {
        mav.setViewName("security/register");
        mav.addObject("registerDto", new RegisterDTO());
        return mav;
    }

    @PostMapping(UrlRoute.URL_REGISTER)
    public ModelAndView login(
        ModelAndView mav,
        @Valid @ModelAttribute("registerDto") RegisterDTO registerDto,
        BindingResult result,
        RedirectAttributes redirectAttributes
    ) {
        if (result.hasErrors()) {
            mav.setViewName("security/register");
            return mav;
        }
        userService.registerGamer(registerDto);
        // Message identique que le pseudo soit libre ou déjà pris :
        // on ne révèle pas à un visiteur quels comptes existent.
        redirectAttributes.addFlashAttribute(
            "flashMessage",
            new FlashMessage(
                "success",
                "Votre compte a été créé avec succès !"
            )
        );
        mav.setViewName("redirect:/login");
        return mav;
    }

}