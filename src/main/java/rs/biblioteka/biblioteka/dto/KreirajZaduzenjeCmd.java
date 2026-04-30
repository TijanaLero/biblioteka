package rs.biblioteka.biblioteka.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class KreirajZaduzenjeCmd {

    @NotNull(message = "ID knjige ne smije biti prazan!")
    private Integer knjigaId;

    @NotNull(message = "ID clana ne smije biti prazan!")
    private Integer clanId;
}
