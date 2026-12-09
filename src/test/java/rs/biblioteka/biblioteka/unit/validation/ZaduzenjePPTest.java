package rs.biblioteka.biblioteka.unit.validation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import rs.biblioteka.biblioteka.exception.BusinessException;
import rs.biblioteka.biblioteka.model.*;
import rs.biblioteka.biblioteka.validation.ZaduzenjePP;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class ZaduzenjePPTest {

    @Autowired
    private ZaduzenjePP zaduzenjePP;

    private Clan standardClan = new Clan(1, "Tijana", "Lero", "tijana@gmail.com",
            LocalDate.of(2026, 3, 17), TipClanarine.STANDARD);

    private Clan premiumClan = new Clan(2, "Sara", "Radosavljevic", "sara@gmail.com",
            LocalDate.of(2026, 4, 18), TipClanarine.PREMIUM);

    @Test
    void daLiZaduzenjePostoji_neBacaException() {

        Zaduzenje zaduzenje = new Zaduzenje(1, 1, 1, LocalDate.now(), LocalDate.now().plusDays(14), null, StatusZaduzenja.AKTIVNO);

        Assertions.assertDoesNotThrow(() -> zaduzenjePP.daLiZaduzenjePostoji(zaduzenje));
    }

    @Test
    void daLiZaduzenjePostoji_bacaException() {

        var ex = Assertions.assertThrows(BusinessException.class, () -> zaduzenjePP.daLiZaduzenjePostoji(null));

        Assertions.assertEquals(404, ex.getCode());
        Assertions.assertEquals("Zaduzenje nije pronadjeno", ex.getMessage());
    }

    @Test
    void dovoljnaKolicina_neBacaException() {

        Knjiga knjiga = new Knjiga(1, "Naslov", "Autor", "isbn-1", 2020, "Drama", 5, 2);

        Assertions.assertDoesNotThrow(() -> zaduzenjePP.dovoljnaKolicina(knjiga));
    }

    @Test
    void dovoljnaKolicina_bacaException() {

        Knjiga knjiga = new Knjiga(1, "Naslov", "Autor", "isbn-1", 2020, "Drama", 5, 0);


        var ex = Assertions.assertThrows(BusinessException.class, () -> zaduzenjePP.dovoljnaKolicina(knjiga));

        Assertions.assertEquals(400, ex.getCode());
        Assertions.assertEquals("Nema dostupnih kopija", ex.getMessage());
    }

    @Test
    void provjeriLimit_standardNeBacaException() {

        List<Zaduzenje> zaduzenja = List.of(
                new Zaduzenje(1, 1, 1, LocalDate.now(), LocalDate.now().plusDays(14), null, StatusZaduzenja.AKTIVNO),
                new Zaduzenje(2, 2, 1, LocalDate.now(), LocalDate.now().plusDays(14), null, StatusZaduzenja.AKTIVNO)
        );

        Assertions.assertDoesNotThrow(() -> zaduzenjePP.provjeriLimit(standardClan, zaduzenja));
    }

    @Test
    void provjeriLimit_standardBacaException() {

        List<Zaduzenje> zaduzenja = List.of(
                new Zaduzenje(1, 1, 1, LocalDate.now(), LocalDate.now().plusDays(14), null, StatusZaduzenja.AKTIVNO),
                new Zaduzenje(2, 2, 1, LocalDate.now(), LocalDate.now().plusDays(14), null, StatusZaduzenja.AKTIVNO),
                new Zaduzenje(3, 3, 1, LocalDate.now(), LocalDate.now().plusDays(14), null, StatusZaduzenja.AKTIVNO)
        );

        var ex = Assertions.assertThrows(BusinessException.class, () -> zaduzenjePP.provjeriLimit(standardClan, zaduzenja));

        Assertions.assertEquals(400, ex.getCode());
        Assertions.assertEquals("Član je dostigao limit zaduženja", ex.getMessage());
    }

    @Test
    void provjeriLimit_premiumNeBacaException() {

        List<Zaduzenje> zaduzenja = List.of(
                new Zaduzenje(1,1,2,LocalDate.now(),LocalDate.now().plusDays(30),null,StatusZaduzenja.AKTIVNO),
                new Zaduzenje(2,2,2,LocalDate.now(),LocalDate.now().plusDays(30),null,StatusZaduzenja.AKTIVNO),
                new Zaduzenje(3,3,2,LocalDate.now(),LocalDate.now().plusDays(30),null,StatusZaduzenja.AKTIVNO),
                new Zaduzenje(4,4,2,LocalDate.now(),LocalDate.now().plusDays(30),null,StatusZaduzenja.AKTIVNO)
        );

        Assertions.assertDoesNotThrow(() -> zaduzenjePP.provjeriLimit(premiumClan, zaduzenja));
    }

    @Test
    void provjeriLimit_premiumBacaException() {

        List<Zaduzenje> zaduzenja = List.of(
                new Zaduzenje(1,1,2,LocalDate.now(),LocalDate.now().plusDays(30),null,StatusZaduzenja.AKTIVNO),
                new Zaduzenje(2,2,2,LocalDate.now(),LocalDate.now().plusDays(30),null,StatusZaduzenja.AKTIVNO),
                new Zaduzenje(3,3,2,LocalDate.now(),LocalDate.now().plusDays(30),null,StatusZaduzenja.AKTIVNO),
                new Zaduzenje(4,4,2,LocalDate.now(),LocalDate.now().plusDays(30),null,StatusZaduzenja.AKTIVNO),
                new Zaduzenje(5,5,2,LocalDate.now(),LocalDate.now().plusDays(30),null,StatusZaduzenja.AKTIVNO)
        );

        var ex = Assertions.assertThrows(BusinessException.class, () -> zaduzenjePP.provjeriLimit(premiumClan, zaduzenja));

        Assertions.assertEquals(400, ex.getCode());
        Assertions.assertEquals("Član je dostigao limit zaduženja", ex.getMessage());
    }

    @Test
    void daLijeStatusVraceno_neBacaException() {

        Zaduzenje zaduzenje = new Zaduzenje(1, 1, 1, LocalDate.now(), LocalDate.now().plusDays(14), null,
                StatusZaduzenja.AKTIVNO);

        Assertions.assertDoesNotThrow(() -> zaduzenjePP.daLijeStatusVraceno(zaduzenje));
    }

    @Test
    void daLijeStatusVraceno_bacaException() {

        Zaduzenje zaduzenje = new Zaduzenje(1, 1, 1, LocalDate.now(), LocalDate.now().plusDays(14), LocalDate.now(),
                StatusZaduzenja.VRACENO);

        var ex = Assertions.assertThrows(BusinessException.class, () -> zaduzenjePP.daLijeStatusVraceno(zaduzenje));

        Assertions.assertEquals(400, ex.getCode());
        Assertions.assertEquals("Knjiga je vec vracena", ex.getMessage());
    }
}
