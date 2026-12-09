package rs.biblioteka.biblioteka.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class KnjigaResult {

    private Integer id;

    private String naslov;

    private String autor;

    private String zanr;

    private Integer dostupnaKolicina;
}
