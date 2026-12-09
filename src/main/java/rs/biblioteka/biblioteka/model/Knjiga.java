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

    private Integer id;

    private String naslov;

    private String autor;

    private String isbn;

    private Integer godinaIzdanja;

    private String zanr;

    private Integer ukupnaKolicina;

    private Integer dostupnaKolicina;
}
