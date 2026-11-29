package fr.kevin.moment_jeux.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class RegisterDTO {

    @Email(message = "L'adresse email n'est pas valide")
    @NotBlank(message = "L'adresse email est obligatoire")
    private String email;

    @NotBlank(message = "Le pseudo est obligatoire")
    @Pattern(
        regexp = "^$|^[A-Za-z0-9_-]{3,30}$",
        message = "Le pseudo doit contenir entre 3 et 30 caractères : lettres sans accent, chiffres, « - » ou « _ »"
    )
    private String nickname;

    @NotBlank(message = "La date de naissance est obligatoire")
    private String birthedAt;

    @NotBlank(message = "Le mot de passe est obligatoire")
    private String password;

}