package rs.biblioteka.biblioteka.validation;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import rs.biblioteka.biblioteka.dto.KreirajKnjiguCmd;
import rs.biblioteka.biblioteka.exception.BusinessException;
import rs.biblioteka.biblioteka.model.Knjiga;

import java.util.List;

@Slf4j
@Component
public class KnjigaPP {

    public void daLiIsbnPostoji(String isbn, List<Knjiga> knjige){
        for (Knjiga knjiga : knjige){
            if(knjiga.getIsbn().equals(isbn)) {
                log.debug("ISBN vec postoji!");
                throw new BusinessException(400, "ISBN već postoji");
            }
        }
    }

    public Knjiga daLiKnjigaPostoji(int id, List<Knjiga> knjige){
        for (Knjiga knjiga : knjige){
            if(knjiga.getId()==id)
                return knjiga;
        }
        log.debug("Knjiga ne postoji!");
        throw new BusinessException(404, "Knjiga nije pronađena");
    }

    public void daLiJeIsbnPrazan(KreirajKnjiguCmd cmd){
        if (cmd.getIsbn() == null || cmd.getIsbn().isEmpty()) {
            //log.debug("ISBN je prazan!");
            throw new BusinessException(400, "ISBN ne smije biti prazan");
        }
    }

    public void ukupnaKolPozitivna(KreirajKnjiguCmd cmd){
        if (cmd.getUkupnaKolicina() == null || cmd.getUkupnaKolicina() <= 0) {
            //log.debug("Ukupna kolicina nije pravilno definisana!");
            throw new BusinessException(400, "Ukupna kolicina mora biti pozitivna");
        }
    }
}
