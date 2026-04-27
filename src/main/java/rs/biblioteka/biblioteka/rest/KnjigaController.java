package rs.biblioteka.biblioteka.rest;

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
        knjige.add(new Knjiga(1,"Enciklopedija mrtvih","Danilo Kis","asdco1",1966,"fantastika",10,10));
        knjige.add(new Knjiga(1,"Doktor Zivago","Boris Pasternak","jkbvf4",1922,"istorijski",10,10));
    }
}
