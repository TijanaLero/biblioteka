package rs.biblioteka.biblioteka.dto;

import lombok.Data;
import rs.biblioteka.biblioteka.model.TipClanarine;

import java.time.LocalDate;

@Data
public class ClanInfo {

    private Integer id;

    private String ime;

    private String prezime;

    private String email;

    private LocalDate datumUclanjenja;

    private TipClanarine tipClanarine;
}
