package rs.biblioteka.biblioteka.unit.validation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import rs.biblioteka.biblioteka.exception.BusinessException;
import rs.biblioteka.biblioteka.model.Clan;
import rs.biblioteka.biblioteka.model.StatusZaduzenja;
import rs.biblioteka.biblioteka.model.TipClanarine;
import rs.biblioteka.biblioteka.model.Zaduzenje;
import rs.biblioteka.biblioteka.validation.ClanPP;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class ClanPPTest {

    @Autowired
    private ClanPP clanPP;

    private List<Clan> clanovi = List.of(
            new Clan(1, "Tijana", "Lero", "tijana@gmail.com", LocalDate.of(2026, 3, 17), TipClanarine.STANDARD),
            new Clan(2, "Sara", "Radosavljevic", "sara@gmail.com", LocalDate.of(2026, 4, 18), TipClanarine.PREMIUM
            )
    );

    @Test
    void daLiEmailPostoji_neBacaException() {

        Assertions.assertDoesNotThrow(() -> clanPP.daLiEmailPostoji("noviemail@gmail.com", clanovi));
    }

    @Test
    void daLiEmailPostoji_bacaException() {

        var ex = Assertions.assertThrows(BusinessException.class,
                () -> clanPP.daLiEmailPostoji("tijana@gmail.com", clanovi));

        Assertions.assertEquals(400, ex.getCode());
        Assertions.assertEquals("Email već postoji", ex.getMessage());
    }

    @Test
    void daLiClanPostoji_neBacaException() {

        Clan clan = new Clan(1, "Tijana", "Lero", "tijana@gmail.com", LocalDate.of(2026, 3, 17), TipClanarine.STANDARD);

        Assertions.assertDoesNotThrow(() -> clanPP.daLiClanPostoji(clan));
    }

    @Test
    void daLiClanPostoji_bacaException() {

        var ex = Assertions.assertThrows(BusinessException.class, () -> clanPP.daLiClanPostoji(null));

        Assertions.assertEquals(404, ex.getCode());
        Assertions.assertEquals("Clan nije pronadjen", ex.getMessage());
    }

    @Test
    void clanImaZaduzenje_neBacaException() {

        Clan clan = clanovi.get(0);

        List<Zaduzenje> zaduzenja = List.of(new Zaduzenje(1, 1, 2, LocalDate.now(), LocalDate.now().plusDays(14), null, StatusZaduzenja.AKTIVNO));

        Assertions.assertDoesNotThrow(() -> clanPP.clanImaZaduzenje(clan, zaduzenja));
    }

    @Test
    void clanImaZaduzenje_bacaException() {

        Clan clan = clanovi.get(0);

        List<Zaduzenje> zaduzenja = List.of(new Zaduzenje(1, 1, 1, LocalDate.now(), LocalDate.now().plusDays(14), null, StatusZaduzenja.AKTIVNO));


        var ex = Assertions.assertThrows(BusinessException.class, () -> clanPP.clanImaZaduzenje(clan, zaduzenja));

        Assertions.assertEquals(400, ex.getCode());
        Assertions.assertEquals("Nije moguće obrisati člana sa aktivnim zaduženjima", ex.getMessage());
    }
}
