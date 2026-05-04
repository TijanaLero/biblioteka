package rs.biblioteka.biblioteka.integration;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import rs.biblioteka.biblioteka.dto.KnjigaInfo;
import rs.biblioteka.biblioteka.dto.KnjigaResult;
import rs.biblioteka.biblioteka.dto.KreirajKnjiguCmd;
import rs.biblioteka.biblioteka.exception.BusinessException;
import rs.biblioteka.biblioteka.service.KnjigaService;

import java.util.List;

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

        List<KnjigaResult> knjige = knjigaService.getKnjige();

        KreirajKnjiguCmd cmd = new KreirajKnjiguCmd("naslov","autor","isbn",2002,"zanr",5);
        KnjigaInfo info = knjigaService.addKnjiga(cmd);

        Assertions.assertNotNull(info);

        //provjera id
        Assertions.assertEquals(knjige.size()+1,info.getId());

        //mapirana polja
        Assertions.assertEquals("autor",info.getAutor());
        Assertions.assertEquals("naslov",info.getNaslov());
        Assertions.assertEquals("zanr",info.getZanr());
        Assertions.assertEquals(5,info.getDostupnaKolicina());
        Assertions.assertEquals(5,info.getUkupnaKolicina());
        Assertions.assertEquals(2002,info.getGodinaIzdanja());
        Assertions.assertEquals("isbn",info.getIsbn());
    }

    @Test
    void kreirajKnjigu_bacaExceptionZaDuplikatIsbn(){

        KreirajKnjiguCmd cmd = new KreirajKnjiguCmd("naslov","autor","rtjjg5",2002,"zanr",5);

        BusinessException ex = Assertions.assertThrows(BusinessException.class, () -> knjigaService.addKnjiga(cmd));

        Assertions.assertEquals(400, ex.getCode());
        Assertions.assertEquals("ISBN već postoji", ex.getMessage());
    }
}
