package rs.biblioteka.biblioteka.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import rs.biblioteka.biblioteka.data.KnjigaData;
import rs.biblioteka.biblioteka.model.Knjiga;

import java.util.List;

@Service
public class KnjigaService {

    @Autowired
    private KnjigaData knjigaData;

    public List<Knjiga> getKnjige(){
        return knjigaData.getAll();
    }

    public Knjiga getKnjiga(int id){
        return knjigaData.getById(id);
    }

    public Knjiga addKnjiga(Knjiga knjiga){

        if (knjiga.getUkupnaKolicina()<=0 || knjiga.getIsbn() == null || knjiga.getIsbn().isEmpty())
            return null;

        int noviId = getKnjige().size()+1;
        Knjiga novaKnjiga = new Knjiga();
        novaKnjiga.setId(noviId);
        novaKnjiga.setAutor(knjiga.getAutor());
        novaKnjiga.setIsbn(knjiga.getIsbn());
        novaKnjiga.setNaslov(knjiga.getNaslov());
        novaKnjiga.setZanr(knjiga.getZanr());
        novaKnjiga.setUkupnaKolicina(knjiga.getUkupnaKolicina());
        novaKnjiga.setGodinaIzdanja(knjiga.getGodinaIzdanja());
        novaKnjiga.setDostupnaKolicina(knjiga.getUkupnaKolicina());

        return knjigaData.add(novaKnjiga);
    }

    public Knjiga updateKnjiga(int id, Knjiga knjiga){

        for (Knjiga k : getKnjige()) {
            if (k.getId() == id) {

                if (knjiga.getNaslov() != null)
                    k.setNaslov(knjiga.getNaslov());

                if (knjiga.getAutor() != null)
                    k.setAutor(knjiga.getAutor());

                if (knjiga.getZanr() != null)
                    k.setZanr(knjiga.getZanr());

                if (knjiga.getUkupnaKolicina() != null && knjiga.getUkupnaKolicina() > 0) {
                    k.setUkupnaKolicina(knjiga.getUkupnaKolicina());
                    k.setDostupnaKolicina(knjiga.getUkupnaKolicina());
                }

                return k;
            }
        }
        return null;
    }

    public Knjiga deleteKnjiga(int id){
        Knjiga postoji = knjigaData.getById(id);

        if (postoji == null)
            return null;

        knjigaData.remove(id);
        return postoji;
    }
}
