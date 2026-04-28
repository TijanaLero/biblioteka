package rs.biblioteka.biblioteka.data;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import rs.biblioteka.biblioteka.model.Knjiga;

import java.util.ArrayList;
import java.util.List;

@Component
public class KnjigaData {

    private List<Knjiga> knjige;

    public KnjigaData() {
        knjige = new ArrayList<>();
        knjige.add(new Knjiga(1,"Tihi Don","Mihail Solohov","rtjjg5",1975,"istorijski",10,10));
        knjige.add(new Knjiga(2,"Enciklopedija mrtvih","Danilo Kis","asdco1",1966,"fantastika",20,13));
        knjige.add(new Knjiga(3,"Doktor Zivago","Boris Pasternak","jkbvf4",1922,"istorijski",7,2));
    }

    public List<Knjiga> getAll(){
        return knjige;
    }

    public Knjiga getById(int id){
        for (Knjiga knjiga: knjige){
            if(knjiga.getId()==id)
                return knjiga;
        }
        return null;
    }

    public Knjiga add(Knjiga knjiga){
        knjige.add(knjiga);
        return knjiga;
    }

    public boolean remove(int id){
        Knjiga knjiga = getById(id);
        if (knjiga == null) return false;

        knjige.remove(knjiga);
        return true;
    }
}
