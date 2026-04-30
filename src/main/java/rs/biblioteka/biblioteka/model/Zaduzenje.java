package rs.biblioteka.biblioteka.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Zaduzenje {

    private Integer id;

    private Integer knjigaId;

    private Integer clanId;

    private LocalDate datumZaduzenja;

    private LocalDate rokVracanja;

    private LocalDate datumVracanja;

    private StatusZaduzenja statusZaduzenja;
}
