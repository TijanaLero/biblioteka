package rs.biblioteka.biblioteka.dto;

import lombok.Data;

@Data
public class KreirajKnjiguCmd {

    private String naslov;

    private String autor;

    private String isbn;

    private Integer godinaIzdanja;

    private String zanr;

    private Integer ukupnaKolicina;
}
