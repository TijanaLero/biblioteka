package rs.biblioteka.biblioteka.rest;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import rs.biblioteka.biblioteka.dto.*;
import rs.biblioteka.biblioteka.service.ZaduzenjeService;

import java.util.List;

@RestController
@RequestMapping("/zaduzenja")
public class ZaduzenjeController {

    @Autowired
    private ZaduzenjeService zaduzenjeService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ZaduzenjeResult> getZaduzenja(){
        return zaduzenjeService.getZaduzenja();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ZaduzenjeInfo getZaduzenje(@PathVariable int id){
        return zaduzenjeService.getZaduzenje(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ZaduzenjeInfo addZaduzenje(@RequestBody @Valid KreirajZaduzenjeCmd cmd){
        return zaduzenjeService.addZaduzenje(cmd);
    }

    @PatchMapping("/{id}/vrati")
    @ResponseStatus(HttpStatus.OK)
    public ZaduzenjeInfo updateZaduzenje(@PathVariable int id) {
        return zaduzenjeService.updateZaduzenje(id);
    }
}
