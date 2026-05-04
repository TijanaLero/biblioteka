package rs.biblioteka.biblioteka.integration;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import rs.biblioteka.biblioteka.dto.KnjigaInfo;
import rs.biblioteka.biblioteka.dto.KnjigaResult;
import rs.biblioteka.biblioteka.exception.BusinessException;
import rs.biblioteka.biblioteka.service.KnjigaService;

@SpringBootTest
public class KnjigaServiceTest {

    @Autowired
    private KnjigaService knjigaService;

    @Test
    void getKnjige_vratiSveKnjige(){

        var result = knjigaService.getKnjige();
        Assertions.assertFalse(result.isEmpty());
        Assertions.assertEquals(3,result.size());

    }

    @Test
    void getKnjigu_vratiKnjiguPoId(){

        var result = knjigaService.getKnjiga(1);
        KnjigaInfo knjigaInfo = result;

        Assertions.assertNotNull(knjigaInfo);
        Assertions.assertEquals("Mihail Solohov",knjigaInfo.getAutor());
        Assertions.assertEquals("Tihi Don",knjigaInfo.getNaslov());
        Assertions.assertEquals("istorijski",knjigaInfo.getZanr());
        Assertions.assertEquals(10,knjigaInfo.getDostupnaKolicina());
        Assertions.assertEquals(10,knjigaInfo.getUkupnaKolicina());
        Assertions.assertEquals(1975,knjigaInfo.getGodinaIzdanja());
        Assertions.assertEquals("rtjjg5",knjigaInfo.getIsbn());

    }

    @Test
    void getKnjigu_bacaExceptionZaNepostojeciId(){
        BusinessException ex = Assertions.assertThrows(BusinessException.class, () -> knjigaService.getKnjiga(7));

        Assertions.assertEquals(404, ex.getCode());
        Assertions.assertEquals("Knjiga nije pronađena", ex.getMessage());
    }

    @Test
    void kreirajKnjigu_uspesnoKreirana(){

    }
}
