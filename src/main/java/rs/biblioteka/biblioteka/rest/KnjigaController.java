package rs.biblioteka.biblioteka.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rs.biblioteka.biblioteka.dto.AzurirajKnjiguCmd;
import rs.biblioteka.biblioteka.dto.KnjigaInfo;
import rs.biblioteka.biblioteka.dto.KnjigaResult;
import rs.biblioteka.biblioteka.dto.KreirajKnjiguCmd;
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
    public ResponseEntity<List<KnjigaResult>> getKnjige(){
        return ResponseEntity.status(200).body(knjigaService.getKnjige());
    }

    @GetMapping("/{id}")
    public ResponseEntity<KnjigaInfo> getKnjiga(@PathVariable int id){
        KnjigaInfo knjiga = knjigaService.getKnjiga(id);
        if (knjiga == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok(knjiga);
    }

    @PostMapping
    public ResponseEntity<KnjigaInfo> addKnjiga(@RequestBody KreirajKnjiguCmd cmd){
        KnjigaInfo nova = knjigaService.addKnjiga(cmd);
        if (nova == null)
            return ResponseEntity.status(400).build();
        return ResponseEntity.status(201).body(nova);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Knjiga> updateKnjiga(@PathVariable int id, @RequestBody AzurirajKnjiguCmd cmd) {
        Knjiga updated = knjigaService.updateKnjiga(id, cmd);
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
