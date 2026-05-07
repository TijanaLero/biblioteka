package rs.biblioteka.biblioteka.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import rs.biblioteka.biblioteka.model.StatusZaduzenja;

import java.time.LocalDate;

@AllArgsConstructor
@Data
public class ZaduzenjeInfo {

    private Integer id;

    private Integer knjigaId;

    private Integer clanId;

    private LocalDate datumZaduzenja;

    private LocalDate rokVracanja;

    private LocalDate datumVracanja;

    private StatusZaduzenja statusZaduzenja;
}
