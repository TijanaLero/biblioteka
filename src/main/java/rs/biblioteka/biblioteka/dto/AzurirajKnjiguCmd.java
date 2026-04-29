package rs.biblioteka.biblioteka.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class AzurirajKnjiguCmd {

    @NotBlank(message = "Naslov ne smije biti prazan!")
    @Max(value = 200, message = "Naslov ne smije biti duzi od 200 karaktera")
    private String naslov;

    @NotBlank(message = "Autor ne smije biti prazan!")
    @Max(value = 150, message = "message = Ime autora ne smije biti duze od 150 karaktera")
    private String autor;

    @NotBlank(message = "Godina izdanja ne smije biti prazna!")
    private Integer godinaIzdanja;

    @NotBlank(message = "Zanr ne smije biti prazan!")
    private String zanr;

    @NotNull(message = "Ukupna kolicina ne smije biti prazna!")
    @Positive(message = "Ukupna kolicina mora biti veca od 0!")
    private Integer ukupnaKolicina;
}
