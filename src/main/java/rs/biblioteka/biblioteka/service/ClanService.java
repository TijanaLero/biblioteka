package rs.biblioteka.biblioteka.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import rs.biblioteka.biblioteka.data.ClanData;
import rs.biblioteka.biblioteka.data.ZaduzenjeData;
import rs.biblioteka.biblioteka.dto.*;
import rs.biblioteka.biblioteka.mapper.ClanMapper;
import rs.biblioteka.biblioteka.mapper.KnjigaMapper;
import rs.biblioteka.biblioteka.model.Clan;
import rs.biblioteka.biblioteka.model.Knjiga;
import rs.biblioteka.biblioteka.validation.ClanPP;
import rs.biblioteka.biblioteka.validation.KnjigaPP;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@Service
public class ClanService {

    @Autowired
    private ClanData clanData;

    @Autowired
    private ClanPP clanPP;

    @Autowired
    private ZaduzenjeData zaduzenjeData;

    public List<ClanResult> getClanovi(){
        return ClanMapper.INSTANCE.toClanResultList(clanData.getAll());
    }

    public ClanInfo getClan(int id){

        return ClanMapper.INSTANCE.toClanInfo(clanPP.daLiClanPostoji(id,clanData.getAll()));
    }

    public ClanInfo addClan(KreirajClanaCmd cmd){

        clanPP.daLiEmailPostoji(cmd.getEmail(), clanData.getAll());

        int noviId = clanData.getAll().size() + 1;

        Clan noviClan = ClanMapper.INSTANCE.toClan(cmd,noviId, LocalDate.now());

        clanData.add(noviClan);

        log.info("Kreiran novi clan sa ID: "+noviId);
        return ClanMapper.INSTANCE.toClanInfo(noviClan);
    }

    public ClanInfo updateClan(int id, AzurirajClanaCmd cmd){

        Clan clan = ClanMapper.INSTANCE.updateClanFromCmd(cmd, clanPP.daLiClanPostoji(id,clanData.getAll()));
        log.info("Clan sa ID: "+ id+" azuriran!");
        return ClanMapper.INSTANCE.toClanInfo(clan);
    }

    public Clan deleteClan(int id){
        Clan c = clanPP.daLiClanPostoji(id,clanData.getAll());

        clanPP.clanImaZaduzenje(c,zaduzenjeData.getAll());

        clanData.remove(id);
        log.info("Clan sa ID: "+ c.getId()+" obrisan!");
        return c;
    }
}
