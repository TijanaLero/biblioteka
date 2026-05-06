package rs.biblioteka.biblioteka.unit.validation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import rs.biblioteka.biblioteka.exception.BusinessException;
import rs.biblioteka.biblioteka.model.Knjiga;
import rs.biblioteka.biblioteka.validation.KnjigaPP;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
public class KnjigaPPTest {

    @Autowired
    private KnjigaPP knjigaPP;

    private List<Knjiga> knjige = List.of(
            new Knjiga(1, "naslov1", "autor1", "isbn-1", 2000, "zanr1", 5, 5),
            new Knjiga(2, "naslov2", "autor2", "isbn-2", 2002, "zanr2", 3, 3)
    );

    @Test
    void daLiIsbnPostoji_neBacaException(){

        Assertions.assertDoesNotThrow(() -> knjigaPP.daLiIsbnPostoji("isbn-3", knjige));
    }

    @Test
    void daLiIsbnPostoji_bacaException() {

        var ex = assertThrows(BusinessException.class, () -> knjigaPP.daLiIsbnPostoji("isbn-1", knjige));

        Assertions.assertEquals(400, ex.getCode());
        Assertions.assertEquals("ISBN već postoji", ex.getMessage());
    }

    @Test
    void daLiKnjigaPostoji_neBacaException() {

        Knjiga k = new Knjiga(1, "naslov1", "autor1", "isbn-1", 2000, "zanr1", 5, 5);
        Assertions.assertDoesNotThrow(() -> knjigaPP.daLiKnjigaPostoji(k));
    }

    @Test
    void daLiKnjigaPostoji_bacaException() {

        var ex = Assertions.assertThrows(BusinessException.class, () -> knjigaPP.daLiKnjigaPostoji(null));

        assertEquals(404, ex.getCode());
        assertEquals("Knjiga nije pronađena", ex.getMessage());
    }

}
