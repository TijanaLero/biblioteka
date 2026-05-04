package rs.biblioteka.biblioteka.validation;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import rs.biblioteka.biblioteka.exception.BusinessException;
import rs.biblioteka.biblioteka.model.Clan;

import java.util.List;

@Slf4j
@Component
public class ClanPP {

    public void daLiEmailPostoji(String email, List<Clan> clanovi) {
        for (Clan clan : clanovi) {
            if (clan.getEmail().equals(email)) {
                log.debug("Email vec postoji!");
                throw new BusinessException(400, "Email već postoji");
            }
        }
    }

    public void daLiClanPostoji(Clan clan){
        if (clan == null)
            throw new BusinessException(404, "Clan nije pronadjen");
    }
}
