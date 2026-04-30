package rs.biblioteka.biblioteka.validation;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import rs.biblioteka.biblioteka.exception.BusinessException;
import rs.biblioteka.biblioteka.model.Zaduzenje;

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

}
