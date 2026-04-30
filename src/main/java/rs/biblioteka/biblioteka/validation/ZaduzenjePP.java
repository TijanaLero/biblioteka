package rs.biblioteka.biblioteka.validation;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import rs.biblioteka.biblioteka.exception.BusinessException;
import rs.biblioteka.biblioteka.model.*;

import java.util.List;

@Slf4j
@Component
public class ZaduzenjePP {

    public Zaduzenje daLiZaduzenjePostoji(int id, List<Zaduzenje> zaduzenja){
        for (Zaduzenje zaduzenje: zaduzenja){
            if(zaduzenje.getId()==id)
                return zaduzenje;
        }
        log.debug("Zaduzenje ne postoji!");
        throw new BusinessException(404, "Zaduzenje nije pronadjeno");
    }

    public void dovoljnaKolicina(Knjiga knjiga){
        if(knjiga.getDostupnaKolicina()<1){
            log.debug("Nema dostupne kopije!");
            throw new BusinessException(400,"Nema dostupnih kopija");
        }
    }

    public void provjeriLimit(Clan clan, List<Zaduzenje> zaduzenja){
        if (clan.getTipClanarine().equals(TipClanarine.STANDARD)){
            int brojac = 0;
            for (Zaduzenje zaduzenje: zaduzenja){
                if(zaduzenje.getClanId()==clan.getId() && zaduzenje.getStatusZaduzenja().equals(StatusZaduzenja.AKTIVNO))
                    brojac++;
            }
            if (brojac >= 3) throw new BusinessException(400,"Član je dostigao limit zaduženja");
        }
        else {
            int brojac = 0;
            for (Zaduzenje zaduzenje: zaduzenja){
                if(zaduzenje.getClanId()==clan.getId() && zaduzenje.getStatusZaduzenja().equals(StatusZaduzenja.AKTIVNO))
                    brojac++;
            }
            if (brojac >= 5) throw new BusinessException(400,"Član je dostigao limit zaduženja");
        }
    }

    public void daLijeStatusVraceno(Zaduzenje zaduzenje){
        if (zaduzenje.getStatusZaduzenja().equals(StatusZaduzenja.VRACENO))
            throw new BusinessException(400,"Knjiga je vec vracena");
    }
}
