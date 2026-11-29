package fr.kevin.moment_jeux.configuration;

import fr.kevin.moment_jeux.mapping.UrlRoute;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.stereotype.Component;

@Component
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth ->
                auth
                    // Spring Security applique la PREMIÈRE règle qui correspond :
                    // les règles les plus restrictives doivent donc être déclarées en premier.
                    // Routes réservées aux modérateurs (toutes méthodes HTTP)
                    .requestMatchers(UrlRoute.URL_GAME_NEW).hasRole("MODERATOR")
                    .requestMatchers(UrlRoute.URL_GAME_UPLOAD_IMAGE + "/**").hasRole("MODERATOR")
                    .requestMatchers(UrlRoute.URL_REVIEW_MODERATE + "/**").hasRole("MODERATOR")
                    .requestMatchers(UrlRoute.URL_EXPORT).hasRole("MODERATOR")
                    // Routes accessibles à tout utilisateur connecté
                    // (dont POST /jeu/{slug} : un joueur publie un avis)
                    .requestMatchers("/").authenticated()
                    .requestMatchers(UrlRoute.URL_GAME + "/**").authenticated()
                    .requestMatchers(UrlRoute.URL_USER + "/**").authenticated()
                    .requestMatchers(UrlRoute.URL_REVIEW + "/**").authenticated()
                    .requestMatchers("/**").permitAll()
            )
            .formLogin(formLogin ->
                formLogin
                    .loginPage(UrlRoute.URL_LOGIN)
                    .defaultSuccessUrl("/", true)
                    .permitAll()
            )
            .logout(logout ->
                logout
                    .logoutSuccessUrl("/login")
                    .permitAll()
            );

        return http.build();
    }

}
