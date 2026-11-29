package fr.kevin.moment_jeux.DTO;

import fr.kevin.moment_jeux.entity.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class GameDTO {

    @NotBlank(message = "La description est obligatoire")
    private String description;

    @NotBlank(message = "La date de sortie est obligatoire")
    private String publishedAt;

    @NotBlank(message = "Le nom est obligatoire")
    private String name;

    @NotEmpty(message = "Choisissez au moins une plateforme")
    private List<Platform> platforms;

    @NotNull(message = "La classification est obligatoire")
    private Classification classification;

    @NotNull(message = "Le genre est obligatoire")
    private Genre genre;

    @NotNull(message = "Le modèle économique est obligatoire")
    private BusinessModel businessModel;

    @NotNull(message = "L'éditeur est obligatoire")
    private Publisher publisher;

}