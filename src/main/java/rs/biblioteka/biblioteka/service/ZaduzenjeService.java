package rs.biblioteka.biblioteka.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import rs.biblioteka.biblioteka.data.ClanData;
import rs.biblioteka.biblioteka.data.KnjigaData;
import rs.biblioteka.biblioteka.data.ZaduzenjeData;
import rs.biblioteka.biblioteka.dto.KreirajZaduzenjeCmd;
import rs.biblioteka.biblioteka.dto.ZaduzenjeInfo;
import rs.biblioteka.biblioteka.dto.ZaduzenjeResult;
import rs.biblioteka.biblioteka.mapper.ZaduzenjeMapper;
import rs.biblioteka.biblioteka.model.*;
import rs.biblioteka.biblioteka.validation.ClanPP;
import rs.biblioteka.biblioteka.validation.KnjigaPP;
import rs.biblioteka.biblioteka.validation.ZaduzenjePP;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@Service
public class ZaduzenjeService {

    @Autowired
    private ZaduzenjeData zaduzenjeData;

    @Autowired
    private ZaduzenjePP zaduzenjePP;

    @Autowired
    private KnjigaData knjigaData;

    @Autowired
    private ClanData clanData;

    @Autowired
    private KnjigaPP knjigaPP;

    @Autowired
    private ClanPP clanPP;

    public List<ZaduzenjeResult> getZaduzenja(){
        return ZaduzenjeMapper.INSTANCE.toZaduzenjeResultList(zaduzenjeData.getAll());
    }

    public ZaduzenjeInfo getZaduzenje(int id){

        Zaduzenje zaduzenje = zaduzenjeData.getById(id);
        zaduzenjePP.daLiZaduzenjePostoji(zaduzenje);

        return ZaduzenjeMapper.INSTANCE.toZaduzenjeInfo(zaduzenje);
    }

    public ZaduzenjeInfo addZaduzenje(KreirajZaduzenjeCmd cmd){

        Knjiga k = knjigaData.getById(cmd.getKnjigaId());
        knjigaPP.daLiKnjigaPostoji(k);

        Clan clan = clanData.getById(cmd.getClanId());
        clanPP.daLiClanPostoji(clan);

        zaduzenjePP.dovoljnaKolicina(knjigaData.getById(cmd.getKnjigaId()));

        zaduzenjePP.provjeriLimit(clanData.getById(cmd.getClanId()), zaduzenjeData.getAll());

        int noviId = zaduzenjeData.getAll().size() + 1;

        Zaduzenje novoZaduzenje = ZaduzenjeMapper.INSTANCE.toZaduzenje(cmd,noviId);

        k.setDostupnaKolicina(k.getDostupnaKolicina()-1);
        novoZaduzenje.setDatumZaduzenja(LocalDate.now());
        if (clanData.getById(cmd.getClanId()).getTipClanarine().equals(TipClanarine.STANDARD)){
            novoZaduzenje.setRokVracanja(LocalDate.now().plusDays(14));
        }else{
            novoZaduzenje.setRokVracanja(LocalDate.now().plusDays(30));
        }
        novoZaduzenje.setStatusZaduzenja(StatusZaduzenja.AKTIVNO);

        zaduzenjeData.add(novoZaduzenje);

        log.info("Zaduzenje kreirano sa ID: "+noviId);
        return ZaduzenjeMapper.INSTANCE.toZaduzenjeInfo(novoZaduzenje);
    }

    public ZaduzenjeInfo updateZaduzenje(int id){

        Zaduzenje zaduzenje = zaduzenjeData.getById(id);
        zaduzenjePP.daLiZaduzenjePostoji(zaduzenje);

        zaduzenjePP.daLijeStatusVraceno(zaduzenje);

        zaduzenje.setDatumVracanja(LocalDate.now());
        zaduzenje.setStatusZaduzenja(StatusZaduzenja.VRACENO);
        Knjiga k = knjigaData.getById(zaduzenjeData.getById(id).getKnjigaId());
        k.setDostupnaKolicina(k.getDostupnaKolicina()+1);

        log.info("Zaduzenje sa ID: "+ id+" azurirano!");
        return ZaduzenjeMapper.INSTANCE.toZaduzenjeInfo(zaduzenje);
    }
}
