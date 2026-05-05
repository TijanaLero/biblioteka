package rs.biblioteka.biblioteka.integration;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import rs.biblioteka.biblioteka.data.KnjigaData;
import rs.biblioteka.biblioteka.dto.KreirajZaduzenjeCmd;
import rs.biblioteka.biblioteka.dto.ZaduzenjeInfo;
import rs.biblioteka.biblioteka.model.StatusZaduzenja;
import rs.biblioteka.biblioteka.service.ZaduzenjeService;

import java.time.LocalDate;

@SpringBootTest
public class ZaduzenjeServiceTest {

    @Autowired
    private ZaduzenjeService zaduzenjeService;

    @Autowired
    private KnjigaData knjigaData;


    @Test
    void addZaduzenje_uspesno() {

        KreirajZaduzenjeCmd cmd = new KreirajZaduzenjeCmd(1, 1);

        ZaduzenjeInfo result = zaduzenjeService.addZaduzenje(cmd);

        Assertions.assertEquals(StatusZaduzenja.AKTIVNO, result.getStatusZaduzenja());

        Assertions.assertEquals(9, knjigaData.getById(1).getDostupnaKolicina());

        Assertions.assertEquals(LocalDate.now().plusDays(14), result.getRokVracanja());
    }

    @Test
    void updateZaduzenje_uspesno() {

        ZaduzenjeInfo result = zaduzenjeService.updateZaduzenje(1);

        Assertions.assertEquals(StatusZaduzenja.VRACENO, result.getStatusZaduzenja());
        Assertions.assertNotNull(result.getDatumVracanja());

        Assertions.assertEquals(10, knjigaData.getById(1).getDostupnaKolicina());
    }

}
