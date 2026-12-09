package rs.biblioteka.biblioteka.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class KnjigaInfo {

    private Integer id;

    private String naslov;

    private String autor;

    private String isbn;

    private Integer godinaIzdanja;

    private String zanr;

    private Integer ukupnaKolicina;

    private Integer dostupnaKolicina;

    public KnjigaInfo() {

    }
}
