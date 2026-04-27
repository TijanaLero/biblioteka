package rs.biblioteka.biblioteka.model;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Knjiga {

    private int id;

    private String naslov;

    private String autor;

    private String isbn;

    private int godinaIzdanja;

    private String zanr;

    private int ukupnaKolicina;

    private int dostupnaKolicina;
}
