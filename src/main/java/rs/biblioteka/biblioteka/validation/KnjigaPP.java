package rs.biblioteka.biblioteka.validation;

import org.springframework.stereotype.Component;
import rs.biblioteka.biblioteka.dto.KreirajKnjiguCmd;
import rs.biblioteka.biblioteka.exception.BusinessException;
import rs.biblioteka.biblioteka.model.Knjiga;

import java.util.List;

@Component
public class KnjigaPP {

    public void daLiIsbnPostoji(String isbn, List<Knjiga> knjige){
        for (Knjiga knjiga : knjige){
            if(knjiga.getIsbn().equals(isbn))
                throw new BusinessException(400, "ISBN već postoji");
        }
    }

    public Knjiga daLiKnjigaPostoji(int id, List<Knjiga> knjige){
        for (Knjiga knjiga : knjige){
            if(knjiga.getId()==id)
                return knjiga;
        }
        throw new BusinessException(404, "Knjiga nije pronađena");
    }

    public void daLiJeIsbnPrazan(KreirajKnjiguCmd cmd){
        if (cmd.getIsbn() == null || cmd.getIsbn().isEmpty())
            throw new BusinessException(400, "ISBN ne sme biti prazan");
    }

    public void ukupnaKolPozitivna(KreirajKnjiguCmd cmd){
        if (cmd.getUkupnaKolicina() == null || cmd.getUkupnaKolicina() <= 0)
            throw new BusinessException(400, "Ukupna kolicina mora biti pozitivna");
    }
}
