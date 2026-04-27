package rs.biblioteka.biblioteka.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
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

}
