package rs.biblioteka.biblioteka.dto;

import lombok.Data;

@Data
public class AzurirajKnjiguCmd {

    private String naslov;

    private String autor;

    private Integer godinaIzdanja;

    private String zanr;

    private Integer ukupnaKolicina;
}
