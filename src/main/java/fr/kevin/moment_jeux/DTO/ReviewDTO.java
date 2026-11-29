package fr.kevin.moment_jeux.DTO;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ReviewDTO {

    @NotBlank(message = "La description est obligatoire")
    private String description;

    @DecimalMin(
        value = "0",
        message = "La note doit être au minimum de 0"
    )
    @DecimalMax(
        value = "20",
        message = "La note doit être au maximum de 20"
    )
    @NotNull(message = "La note est obligatoire")
    private Float rating;

}