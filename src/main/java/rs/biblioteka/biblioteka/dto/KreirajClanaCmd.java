package rs.biblioteka.biblioteka.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import rs.biblioteka.biblioteka.model.TipClanarine;

import java.time.LocalDate;

@Data
public class KreirajClanaCmd {

    @NotBlank(message = "Ime ne smije biti prazno!")
    private String ime;

    @NotBlank(message = "Prezime ne smije biti prazno!")
    private String prezime;

    @NotBlank(message = "Email ne smije biti prazan!")
    @Email(message = "Email mora biti u adekvatnom formatu!")
    private String email;

    @NotNull
    private TipClanarine tipClanarine;

}
