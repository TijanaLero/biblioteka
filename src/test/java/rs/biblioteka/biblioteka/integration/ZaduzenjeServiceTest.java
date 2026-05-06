package rs.biblioteka.biblioteka.integration;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import rs.biblioteka.biblioteka.data.ClanData;
import rs.biblioteka.biblioteka.data.KnjigaData;
import rs.biblioteka.biblioteka.data.ZaduzenjeData;
import rs.biblioteka.biblioteka.dto.KreirajZaduzenjeCmd;
import rs.biblioteka.biblioteka.dto.ZaduzenjeInfo;
import rs.biblioteka.biblioteka.exception.BusinessException;
import rs.biblioteka.biblioteka.model.*;
import rs.biblioteka.biblioteka.service.ZaduzenjeService;

import java.time.LocalDate;

@SpringBootTest
public class ZaduzenjeServiceTest {

    @Autowired
    private ZaduzenjeService zaduzenjeService;

    @Autowired
    private KnjigaData knjigaData;

    @Autowired
    private ZaduzenjeData zaduzenjeData;

    @Autowired
    private ClanData clanData;

    @BeforeEach
    void setUp() {

        zaduzenjeData.getAll().clear();

        knjigaData.getAll().clear();

       clanData.getAll().clear();
    }

    @Test
    void addZaduzenje_uspesno() {

        Knjiga knjiga = new Knjiga(1, "Naslov", "Autor", "isbn", 2000, "zanr", 5, 5);
        knjigaData.add(knjiga);

        Clan clan = new Clan(1, "Ime","Prezime","email", LocalDate.of(2025,5,5), TipClanarine.STANDARD);
        clanData.add(clan);

        KreirajZaduzenjeCmd cmd = new KreirajZaduzenjeCmd(1, 1);

        ZaduzenjeInfo result = zaduzenjeService.addZaduzenje(cmd);

        Assertions.assertEquals(StatusZaduzenja.AKTIVNO, result.getStatusZaduzenja());

        Assertions.assertEquals(4, knjigaData.getById(1).getDostupnaKolicina());

        Assertions.assertEquals(LocalDate.now().plusDays(14), result.getRokVracanja());
    }

    @Test
    void updateZaduzenje_uspesno() {

        Knjiga knjiga = new Knjiga(1, "Naslov", "Autor", "isbn", 2000, "zanr", 5, 4);
        knjigaData.add(knjiga);

        Clan clan = new Clan(1, "Ime","Prezime","email", LocalDate.of(2025,5,5), TipClanarine.STANDARD);
        clanData.add(clan);

        Zaduzenje z = new Zaduzenje();
        z.setId(1);
        z.setClanId(1);
        z.setKnjigaId(1);
        z.setStatusZaduzenja(StatusZaduzenja.AKTIVNO);
        zaduzenjeData.add(z);

        ZaduzenjeInfo result = zaduzenjeService.updateZaduzenje(1);

        Assertions.assertEquals(StatusZaduzenja.VRACENO, result.getStatusZaduzenja());
        Assertions.assertNotNull(result.getDatumVracanja());

        Assertions.assertEquals(5, knjigaData.getById(1).getDostupnaKolicina());
    }

    @Test
    void addZaduzenje_nemaKopija(){

        Knjiga knjiga = new Knjiga(1, "Naslov", "Autor", "isbn", 2000, "zanr", 5, 0);
        knjigaData.add(knjiga);

        Clan clan = new Clan(1, "Ime","Prezime","email", LocalDate.of(2025,5,5), TipClanarine.STANDARD);
        clanData.add(clan);

        KreirajZaduzenjeCmd cmd = new KreirajZaduzenjeCmd(1, 1);

        var ex = Assertions.assertThrows(BusinessException.class, () -> zaduzenjeService.addZaduzenje(cmd));

        Assertions.assertEquals(400, ex.getCode());
        Assertions.assertEquals("Nema dostupnih kopija", ex.getMessage());
    }

    @Test
    void addZaduzenje_standardLimit(){

        Knjiga knjiga = new Knjiga(1, "Naslov", "Autor", "isbn", 2000, "zanr", 5, 5);
        knjigaData.add(knjiga);

        Clan clan = new Clan(1, "Ime","Prezime","email", LocalDate.of(2025,5,5), TipClanarine.STANDARD);
        clanData.add(clan);

        for (int i = 1; i <= 3; i++) {
            Zaduzenje z = new Zaduzenje();
            z.setId(i);
            z.setClanId(1);
            z.setKnjigaId(1);
            z.setStatusZaduzenja(StatusZaduzenja.AKTIVNO);
            zaduzenjeData.add(z);
        }

        KreirajZaduzenjeCmd cmd = new KreirajZaduzenjeCmd(1, 1);

        var ex = Assertions.assertThrows(BusinessException.class, () -> zaduzenjeService.addZaduzenje(cmd));

        Assertions.assertEquals(400, ex.getCode());
        Assertions.assertEquals("Član je dostigao limit zaduženja", ex.getMessage());
    }

    @Test
    void addZaduzenje_premiumLimit(){

        Knjiga knjiga = new Knjiga(1, "Naslov", "Autor", "isbn", 2000, "zanr", 5, 5);
        knjigaData.add(knjiga);

        Clan clan = new Clan(1, "Ime","Prezime","email", LocalDate.of(2025,5,5), TipClanarine.PREMIUM);
        clanData.add(clan);

        for (int i = 1; i <= 5; i++) {
            Zaduzenje z = new Zaduzenje();
            z.setId(i);
            z.setClanId(1);
            z.setKnjigaId(1);
            z.setStatusZaduzenja(StatusZaduzenja.AKTIVNO);
            zaduzenjeData.add(z);
        }

        KreirajZaduzenjeCmd cmd = new KreirajZaduzenjeCmd(1, 1);

        var ex = Assertions.assertThrows(BusinessException.class, () -> zaduzenjeService.addZaduzenje(cmd));

        Assertions.assertEquals(400, ex.getCode());
        Assertions.assertEquals("Član je dostigao limit zaduženja", ex.getMessage());
    }

    @Test
    void updateZaduzenje_vecVraceno() {

        Zaduzenje z = new Zaduzenje();
        z.setId(1);
        z.setClanId(1);
        z.setKnjigaId(1);
        z.setStatusZaduzenja(StatusZaduzenja.VRACENO);
        zaduzenjeData.add(z);

        var ex = Assertions.assertThrows(BusinessException.class, () -> zaduzenjeService.updateZaduzenje(1));

        Assertions.assertEquals(400, ex.getCode());
        Assertions.assertEquals("Knjiga je vec vracena", ex.getMessage());
    }

    @Test
    void addZaduzenje_nepostojecaKnjiga() {

        Clan clan = new Clan(1, "Ime","Prezime","email", LocalDate.of(2025,5,5), TipClanarine.PREMIUM);
        clanData.add(clan);

        KreirajZaduzenjeCmd cmd = new KreirajZaduzenjeCmd(1, 1);

        var ex = Assertions.assertThrows(BusinessException.class, () -> zaduzenjeService.addZaduzenje(cmd));

        Assertions.assertEquals(404, ex.getCode());
        Assertions.assertEquals("Knjiga nije pronađena", ex.getMessage());
    }

    @Test
    void addZaduzenje_nepostojeciClan() {

        Knjiga knjiga = new Knjiga(1, "Naslov", "Autor", "isbn", 2000, "zanr", 5, 5);
        knjigaData.add(knjiga);

        KreirajZaduzenjeCmd cmd = new KreirajZaduzenjeCmd(1, 1);

        var ex = Assertions.assertThrows(BusinessException.class, () -> zaduzenjeService.addZaduzenje(cmd));

        Assertions.assertEquals(404, ex.getCode());
        Assertions.assertEquals("Clan nije pronadjen", ex.getMessage());
    }
}
