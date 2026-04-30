package rs.biblioteka.biblioteka.data;

import org.springframework.stereotype.Component;
import rs.biblioteka.biblioteka.model.Zaduzenje;
import rs.biblioteka.biblioteka.model.StatusZaduzenja;
import rs.biblioteka.biblioteka.model.Zaduzenje;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class ZaduzenjeData {

    private List<Zaduzenje> zaduzenja;

    public ZaduzenjeData(){
        zaduzenja = new ArrayList<>();
        zaduzenja.add(new Zaduzenje(1,2,1, LocalDate.of(2026,4,20),LocalDate.of(2026,5,5),null, StatusZaduzenja.AKTIVNO));
        zaduzenja.add(new Zaduzenje(2,1,3, LocalDate.of(2026,3,11),LocalDate.of(2026,4,10),LocalDate.of(2026,4,4), StatusZaduzenja.VRACENO));
        zaduzenja.add(new Zaduzenje(3,3,2, LocalDate.of(2026,4,30),LocalDate.of(2026,5,15),null, StatusZaduzenja.AKTIVNO));
    }

    public List<Zaduzenje> getAll(){
        return zaduzenja;
    }

    public Zaduzenje getById(int id){
        for (Zaduzenje zaduzenje: zaduzenja){
            if(zaduzenje.getId()==id)
                return zaduzenje;
        }
        return null;
    }

    public Zaduzenje add(Zaduzenje zaduzenje){
        zaduzenja.add(zaduzenje);
        return zaduzenje;
    }
}
