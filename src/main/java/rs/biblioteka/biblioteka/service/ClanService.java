package rs.biblioteka.biblioteka.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import rs.biblioteka.biblioteka.data.ClanData;
import rs.biblioteka.biblioteka.data.ZaduzenjeData;
import rs.biblioteka.biblioteka.dto.*;
import rs.biblioteka.biblioteka.dto.AzurirajClanaCmd;
import rs.biblioteka.biblioteka.dto.ClanInfo;
import rs.biblioteka.biblioteka.dto.ClanResult;
import rs.biblioteka.biblioteka.dto.KreirajClanaCmd;
import rs.biblioteka.biblioteka.mapper.ClanMapper;
import rs.biblioteka.biblioteka.model.Clan;
import rs.biblioteka.biblioteka.validation.ClanPP;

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

        Clan clan = clanData.getById(id);
        clanPP.daLiClanPostoji(clan);

        return ClanMapper.INSTANCE.toClanInfo(clan);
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

        Clan clan = clanData.getById(id);
        clanPP.daLiClanPostoji(clan);

        Clan noviClan = ClanMapper.INSTANCE.updateClanFromCmd(cmd,clan);
        log.info("Clan sa ID: "+ id+" azuriran!");
        return ClanMapper.INSTANCE.toClanInfo(noviClan);
    }

    public void deleteClan(int id){
        Clan clan = clanData.getById(id);
        clanPP.daLiClanPostoji(clan);

        clanPP.clanImaZaduzenje(clan,zaduzenjeData.getAll());

        clanData.remove(id);
        log.info("Clan sa ID: "+ clan.getId()+" obrisan!");
    }
}
