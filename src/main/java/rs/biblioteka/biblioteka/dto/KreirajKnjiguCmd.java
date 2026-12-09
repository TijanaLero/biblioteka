package rs.biblioteka.biblioteka.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class KreirajKnjiguCmd {

    @NotBlank(message = "Naslov ne smije biti prazan!")
    @Size(max = 200, message = "Naslov ne smije biti duzi od 200 karaktera")
    private String naslov;

    @NotBlank(message = "Autor ne smije biti prazan!")
    @Size(max = 150, message = "message = Ime autora ne smije biti duze od 150 karaktera")
    private String autor;

    @NotBlank(message = "ISBN ne smije biti prazan!")
    private String isbn;

    @NotNull(message = "Godina izdanja ne smije biti prazna!")
    private Integer godinaIzdanja;

    @NotBlank(message = "Zanr ne smije biti prazan!")
    private String zanr;

    @NotNull(message = "Ukupna kolicina ne smije biti prazna!")
    @Positive(message = "Ukupna kolicina mora biti veca od 0!")
    private Integer ukupnaKolicina;
}
