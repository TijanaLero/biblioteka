package rs.biblioteka.biblioteka.validation;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import rs.biblioteka.biblioteka.exception.BusinessException;
import rs.biblioteka.biblioteka.model.Clan;
import rs.biblioteka.biblioteka.model.StatusZaduzenja;
import rs.biblioteka.biblioteka.model.Zaduzenje;

import java.util.List;

@Slf4j
@Component
public class ClanPP {

    public void daLiEmailPostoji(String email, List<Clan> clanovi){
        for (Clan clan : clanovi){
            if(clan.getEmail().equals(email)) {
                log.debug("Email vec postoji!");
                throw new BusinessException(400, "Email već postoji");
            }
        }
    }

    public Clan daLiClanPostoji(int id, List<Clan> clanovi){
        for (Clan clan : clanovi){
            if(clan.getId()==id)
                return clan;
        }
        log.debug("Clan ne postoji!");
        throw new BusinessException(404, "Clan nije pronadjen");
    }

    public void clanImaZaduzenje(Clan clan, List<Zaduzenje> zaduzenja){
        for (Zaduzenje zaduzenje: zaduzenja){
            if(zaduzenje.getClanId() == clan.getId() && zaduzenje.getStatusZaduzenja().equals(StatusZaduzenja.AKTIVNO))
                throw new BusinessException(400, "Nije moguće obrisati člana sa aktivnim zaduženjima");
        }
    }
}
