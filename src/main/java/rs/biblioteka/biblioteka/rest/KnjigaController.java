package rs.biblioteka.biblioteka.rest;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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
    @ResponseStatus(HttpStatus.OK)
    public List<KnjigaResult> getKnjige(){
        return knjigaService.getKnjige();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public KnjigaInfo getKnjiga(@PathVariable int id){
        return knjigaService.getKnjiga(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public KnjigaInfo addKnjiga(@RequestBody @Valid KreirajKnjiguCmd cmd){
        return knjigaService.addKnjiga(cmd);
    }

    @PatchMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public KnjigaInfo updateKnjiga(@PathVariable int id, @RequestBody @Valid AzurirajKnjiguCmd cmd) {
        return knjigaService.updateKnjiga(id, cmd);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteKnjiga(@PathVariable int id){
        knjigaService.deleteKnjiga(id);
    }
}
