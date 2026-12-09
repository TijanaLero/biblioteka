package rs.biblioteka.biblioteka.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rs.biblioteka.biblioteka.model.Knjiga;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/knjige")
public class KnjigaController {

    private List<Knjiga> knjige;

    public KnjigaController() {
        knjige = new ArrayList<>();
        knjige.add(new Knjiga(1,"Tihi Don","Mihail Solohov","rtjjg5",1975,"istorijski",10,10));
        knjige.add(new Knjiga(2,"Enciklopedija mrtvih","Danilo Kis","asdco1",1966,"fantastika",20,13));
        knjige.add(new Knjiga(3,"Doktor Zivago","Boris Pasternak","jkbvf4",1922,"istorijski",7,2));
    }

    @GetMapping
    public ResponseEntity<List<Knjiga>> getKnjige(){
        return ResponseEntity.status(200).body(knjige);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Knjiga> getKnjiga(@PathVariable int id){
        for (Knjiga knjiga: knjige){
            if(knjiga.getId()==id)
                return ResponseEntity.status(200).body(knjiga);
        }
        return ResponseEntity.status(404).build();
    }

    @PostMapping
    public ResponseEntity<Knjiga> addKnjiga(@RequestBody Knjiga knjiga){

        if (knjiga.getUkupnaKolicina()<=0 || knjiga.getIsbn() == null || knjiga.getIsbn().isEmpty())
            return ResponseEntity.status(400).build();

        int noviId = knjige.size()+1;
        Knjiga novaKnjiga = new Knjiga();
        novaKnjiga.setId(noviId);
        novaKnjiga.setAutor(knjiga.getAutor());
        novaKnjiga.setIsbn(knjiga.getIsbn());
        novaKnjiga.setNaslov(knjiga.getNaslov());
        novaKnjiga.setZanr(knjiga.getZanr());
        novaKnjiga.setUkupnaKolicina(knjiga.getUkupnaKolicina());
        novaKnjiga.setGodinaIzdanja(knjiga.getGodinaIzdanja());
        novaKnjiga.setDostupnaKolicina(knjiga.getUkupnaKolicina());

        knjige.add(novaKnjiga);
        return ResponseEntity.status(201).body(novaKnjiga);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Knjiga> updateKnjiga(@PathVariable int id, @RequestBody Knjiga knjiga) {

        for (Knjiga k : knjige) {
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

                return ResponseEntity.ok(k);
            }
        }

        return ResponseEntity.status(404).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteKnjiga(@PathVariable int id){
        for (Knjiga k : knjige){
            if (k.getId() == id){
                knjige.remove(k);
                return ResponseEntity.status(204).build();
            }
        }
        return ResponseEntity.status(404).build();
    }
}
