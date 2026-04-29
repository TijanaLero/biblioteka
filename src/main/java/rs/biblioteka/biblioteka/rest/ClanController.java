package rs.biblioteka.biblioteka.rest;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import rs.biblioteka.biblioteka.dto.*;
import rs.biblioteka.biblioteka.service.ClanService;
import rs.biblioteka.biblioteka.service.KnjigaService;

import java.util.List;

@RestController
@RequestMapping("/clanovi")
public class ClanController {

    @Autowired
    private ClanService clanService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ClanResult> getClanovi(){
        return clanService.getClanovi();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ClanInfo getClan(@PathVariable int id){
        return clanService.getClan(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClanInfo addClan(@RequestBody @Valid KreirajClanaCmd cmd){
        return clanService.addClan(cmd);
    }

    @PatchMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ClanInfo updateClan(@PathVariable int id, @RequestBody @Valid AzurirajClanaCmd cmd) {
        return clanService.updateClan(id, cmd);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteClan(@PathVariable int id){
        clanService.deleteClan(id);
    }
}
