package rs.biblioteka.biblioteka.data;

import org.springframework.stereotype.Component;
import rs.biblioteka.biblioteka.model.Clan;
import rs.biblioteka.biblioteka.model.Knjiga;
import rs.biblioteka.biblioteka.model.TipClanarine;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class ClanData {

    private List<Clan> clanovi;

    public ClanData(){
        clanovi = new ArrayList<>();
        clanovi.add(new Clan(1,"Tijana","Lero","tijana.lero@gmail.com", LocalDate.of(2026,3,17), TipClanarine.STANDARD));
        clanovi.add(new Clan(2,"Sara","Radosavljevic","saradosavljevic02@gmail.com", LocalDate.of(2026,4,18), TipClanarine.STANDARD));
        clanovi.add(new Clan(3,"Bojana","Kostic","bojana.kostic07@gmail.com", LocalDate.of(2025,9,22), TipClanarine.PREMIUM));
    }

    public List<Clan> getAll(){
        return clanovi;
    }

    public Clan getById(int id){
        for (Clan clan : clanovi){
            if(clan.getId()==id)
                return clan;
        }
        return null;
    }

    public Clan add(Clan clan){
        clanovi.add(clan);
        return clan;
    }

    public boolean remove(int id){
        Clan clan = getById(id);
        if (clan == null) return false;

        clanovi.remove(clan);
        return true;
    }
}
