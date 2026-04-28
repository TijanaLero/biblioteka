package rs.biblioteka.biblioteka.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import rs.biblioteka.biblioteka.data.KnjigaData;
import rs.biblioteka.biblioteka.dto.AzurirajKnjiguCmd;
import rs.biblioteka.biblioteka.dto.KnjigaInfo;
import rs.biblioteka.biblioteka.dto.KnjigaResult;
import rs.biblioteka.biblioteka.dto.KreirajKnjiguCmd;
import rs.biblioteka.biblioteka.exception.BusinessException;
import rs.biblioteka.biblioteka.model.Knjiga;

import java.util.ArrayList;
import java.util.List;

@Service
public class KnjigaService {

    @Autowired
    private KnjigaData knjigaData;

    public List<KnjigaResult> getKnjige(){
        List<KnjigaResult> result = new ArrayList<>();

        for (Knjiga knjiga : knjigaData.getAll()) {

            KnjigaResult dto = new KnjigaResult();

            dto.setId(knjiga.getId());
            dto.setNaslov(knjiga.getNaslov());
            dto.setAutor(knjiga.getAutor());
            dto.setZanr(knjiga.getZanr());
            dto.setDostupnaKolicina(knjiga.getDostupnaKolicina());

            result.add(dto);
        }

        return result;
    }

    public KnjigaInfo getKnjiga(int id){

        Knjiga knjiga = knjigaData.getById(id);

        if (knjiga == null)
            throw new BusinessException(404, "Knjiga nije pronađena");

        KnjigaInfo dto = new KnjigaInfo();

        dto.setId(knjiga.getId());
        dto.setNaslov(knjiga.getNaslov());
        dto.setAutor(knjiga.getAutor());
        dto.setIsbn(knjiga.getIsbn());
        dto.setGodinaIzdanja(knjiga.getGodinaIzdanja());
        dto.setZanr(knjiga.getZanr());
        dto.setUkupnaKolicina(knjiga.getUkupnaKolicina());
        dto.setDostupnaKolicina(knjiga.getDostupnaKolicina());

        return dto;
    }

    public KnjigaInfo addKnjiga(KreirajKnjiguCmd cmd){

        if (cmd.getUkupnaKolicina() == null || cmd.getUkupnaKolicina() <= 0)
            throw new BusinessException(400, "Ukupna kolicina mora biti pozitivna");
        if (cmd.getIsbn() == null || cmd.getIsbn().isEmpty())
            throw new BusinessException(400, "ISBN ne sme biti prazan");

        int noviId = knjigaData.getAll().size() + 1;

        Knjiga novaKnjiga = new Knjiga();
        novaKnjiga.setId(noviId);
        novaKnjiga.setAutor(cmd.getAutor());
        novaKnjiga.setIsbn(cmd.getIsbn());
        novaKnjiga.setNaslov(cmd.getNaslov());
        novaKnjiga.setZanr(cmd.getZanr());
        novaKnjiga.setUkupnaKolicina(cmd.getUkupnaKolicina());
        novaKnjiga.setGodinaIzdanja(cmd.getGodinaIzdanja());
        novaKnjiga.setDostupnaKolicina(cmd.getUkupnaKolicina());

        knjigaData.add(novaKnjiga);

        KnjigaInfo info = new KnjigaInfo();
        info.setId(noviId);
        info.setAutor(novaKnjiga.getAutor());
        info.setIsbn(novaKnjiga.getIsbn());
        info.setNaslov(novaKnjiga.getNaslov());
        info.setZanr(novaKnjiga.getZanr());
        info.setUkupnaKolicina(novaKnjiga.getUkupnaKolicina());
        info.setGodinaIzdanja(novaKnjiga.getGodinaIzdanja());
        info.setDostupnaKolicina(novaKnjiga.getUkupnaKolicina());

        return info;
    }

    public KnjigaInfo updateKnjiga(int id, AzurirajKnjiguCmd cmd){

        Knjiga knjiga = knjigaData.getById(id);

        if (knjiga == null)
            throw new BusinessException(404, "Knjiga nije pronađena");

        KnjigaInfo info = new KnjigaInfo();

        info.setId(id);
        info.setIsbn(knjiga.getIsbn());

        if (cmd.getNaslov() != null)
            info.setNaslov(cmd.getNaslov());

        if (cmd.getAutor() != null)
            info.setAutor(cmd.getAutor());

        if (cmd.getZanr() != null)
            info.setZanr(cmd.getZanr());

        if (cmd.getGodinaIzdanja() != null)
            info.setGodinaIzdanja(cmd.getGodinaIzdanja());

        if (cmd.getUkupnaKolicina() != null && cmd.getUkupnaKolicina() > 0) {
            info.setUkupnaKolicina(cmd.getUkupnaKolicina());
            info.setDostupnaKolicina(cmd.getUkupnaKolicina());
        }

        return info;
    }

    public Knjiga deleteKnjiga(int id){
        Knjiga postojeca = knjigaData.getById(id);

        if (postojeca == null)
            throw new BusinessException(404, "Knjiga nije pronađena");

        knjigaData.remove(id);
        return postojeca;
    }
}
