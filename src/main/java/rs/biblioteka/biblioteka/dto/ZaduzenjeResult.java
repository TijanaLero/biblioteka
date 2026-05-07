package rs.biblioteka.biblioteka.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import rs.biblioteka.biblioteka.model.StatusZaduzenja;

import java.time.LocalDate;

@AllArgsConstructor
@Data
public class ZaduzenjeResult {

    private Integer id;

    private Integer knjigaId;

    private Integer clanId;

    private LocalDate datumZaduzenja;

    private StatusZaduzenja statusZaduzenja;
}
