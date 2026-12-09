package rs.biblioteka.biblioteka.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import rs.biblioteka.biblioteka.model.TipClanarine;

@AllArgsConstructor
@Data
public class ClanResult {

    private Integer id;

    private String ime;

    private String prezime;

    private TipClanarine tipClanarine;
}
