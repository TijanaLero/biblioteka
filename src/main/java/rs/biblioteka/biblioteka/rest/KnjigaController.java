package rs.biblioteka.biblioteka.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rs.biblioteka.biblioteka.model.Knjiga;
import rs.biblioteka.biblioteka.service.KnjigaService;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/knjige")
public class KnjigaController {

    @Autowired
    private KnjigaService knjigaService;

    @GetMapping
    public ResponseEntity<List<Knjiga>> getKnjige(){
        return ResponseEntity.status(200).body(knjigaService.getKnjige());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Knjiga> getKnjiga(@PathVariable int id){
        if (knjigaService.getKnjiga(id)!=null)
            return ResponseEntity.status(200).body(knjigaService.getKnjiga(id));
        return ResponseEntity.status(404).build();
    }

    @PostMapping
    public ResponseEntity<Knjiga> addKnjiga(@RequestBody Knjiga knjiga){
        Knjiga nova = knjigaService.addKnjiga(knjiga);
        if (nova == null)
            return ResponseEntity.status(400).build();
        return ResponseEntity.status(201).body(nova);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Knjiga> updateKnjiga(@PathVariable int id, @RequestBody Knjiga knjiga) {
        Knjiga updated = knjigaService.updateKnjiga(id, knjiga);
        if (updated == null)
            return ResponseEntity.status(404).build();
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteKnjiga(@PathVariable int id){
        Knjiga deleted = knjigaService.deleteKnjiga(id);
        if (deleted == null)
            return ResponseEntity.status(404).build();
        return ResponseEntity.status(204).build();
    }
}
