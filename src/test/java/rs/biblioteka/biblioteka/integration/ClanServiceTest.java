package rs.biblioteka.biblioteka.integration;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import rs.biblioteka.biblioteka.data.ClanData;
import rs.biblioteka.biblioteka.dto.ClanInfo;
import rs.biblioteka.biblioteka.dto.ClanResult;
import rs.biblioteka.biblioteka.dto.KreirajClanaCmd;
import rs.biblioteka.biblioteka.exception.BusinessException;
import rs.biblioteka.biblioteka.model.Clan;
import rs.biblioteka.biblioteka.model.TipClanarine;
import rs.biblioteka.biblioteka.service.ClanService;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class ClanServiceTest {

    @Autowired
    private ClanService clanService;

    @Autowired
    private ClanData clanData;

    @BeforeEach
    void setUp() {
        clanData.getAll().clear();

        clanData.getAll().add(new Clan(1,"Tijana","Lero","tijana.lero@gmail.com",
                LocalDate.of(2026,3,17), TipClanarine.STANDARD));

        clanData.getAll().add(new Clan(2,"Sara","Radosavljevic","saradosavljevic02@gmail.com",
                LocalDate.of(2026,4,18), TipClanarine.STANDARD));

        clanData.getAll().add(new Clan(3,"Bojana","Kostic","bojana.kostic07@gmail.com",
                LocalDate.of(2025,9,22), TipClanarine.PREMIUM));
    }

    @Test
    void getClanovi_vratiSveClanove(){

        var result = clanService.getClanovi();
        Assertions.assertFalse(result.isEmpty());
        Assertions.assertEquals(3,result.size());

    }

    @Test
    void getClana_vratiClanaPoId(){

        var result = clanService.getClan(1);
        ClanInfo clanInfo = result;

        Assertions.assertNotNull(clanInfo);
        Assertions.assertEquals("Tijana",clanInfo.getIme());
        Assertions.assertEquals("Lero",clanInfo.getPrezime());
        Assertions.assertEquals("tijana.lero@gmail.com",clanInfo.getEmail());
        Assertions.assertEquals(LocalDate.of(2026,3,17),clanInfo.getDatumUclanjenja());
        Assertions.assertEquals(TipClanarine.STANDARD,clanInfo.getTipClanarine());

    }

    @Test
    void getClana_bacaExceptionZaNepostojeciId(){
        BusinessException ex = Assertions.assertThrows(BusinessException.class, () -> clanService.getClan(5));

        Assertions.assertEquals(404, ex.getCode());
        Assertions.assertEquals("Clan nije pronadjen", ex.getMessage());
    }

    @Test
    void kreirajClana_uspesnoKreiran(){

        List<ClanResult> clanovi = clanService.getClanovi();

        KreirajClanaCmd cmd = new KreirajClanaCmd("ime","prezime","email",TipClanarine.STANDARD);
        ClanInfo info = clanService.addClan(cmd);

        Assertions.assertNotNull(info);

        //provjera id
        Assertions.assertEquals(clanovi.size()+1,info.getId());

        //mapirana polja
        Assertions.assertEquals("ime",info.getIme());
        Assertions.assertEquals("prezime",info.getPrezime());
        Assertions.assertEquals("email",info.getEmail());
        Assertions.assertEquals(LocalDate.now(),info.getDatumUclanjenja());
        Assertions.assertEquals(TipClanarine.STANDARD,info.getTipClanarine());
    }

    @Test
    void kreirajClana_bacaExceptionZaDuplikatEmaila(){

        KreirajClanaCmd cmd = new KreirajClanaCmd("ime","prezime","tijana.lero@gmail.com",TipClanarine.STANDARD);

        BusinessException ex = Assertions.assertThrows(BusinessException.class, () -> clanService.addClan(cmd));

        Assertions.assertEquals(400, ex.getCode());
        Assertions.assertEquals("Email već postoji", ex.getMessage());
    }

}
