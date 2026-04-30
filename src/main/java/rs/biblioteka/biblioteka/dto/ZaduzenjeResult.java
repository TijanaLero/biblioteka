package rs.biblioteka.biblioteka.dto;

import lombok.Data;
import rs.biblioteka.biblioteka.model.StatusZaduzenja;

import java.time.LocalDate;

@Data
public class ZaduzenjeResult {

    private Integer id;

    private Integer knjigaId;

    private Integer clanId;

    private LocalDate datumZaduzenja;

    private StatusZaduzenja statusZaduzenja;
}
