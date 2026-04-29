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
public class Clan {

    private Integer id;

    private String ime;

    private String prezime;

    private String email;

    private LocalDate datumUclanjenja;

    private TipClanarine tipClanarine;

}
