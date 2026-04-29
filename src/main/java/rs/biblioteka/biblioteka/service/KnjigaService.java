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
import rs.biblioteka.biblioteka.mapper.KnjigaMapper;
import rs.biblioteka.biblioteka.model.Knjiga;
import rs.biblioteka.biblioteka.validation.KnjigaPP;

import java.util.ArrayList;
import java.util.List;

@Service
public class KnjigaService {

    @Autowired
    private KnjigaData knjigaData;

    @Autowired
    private KnjigaPP knjigaPP;

    public List<KnjigaResult> getKnjige(){
        return KnjigaMapper.INSTANCE.toKnjigaResultList(knjigaData.getAll());
    }

    public KnjigaInfo getKnjiga(int id){

        return KnjigaMapper.INSTANCE.toKnjigaInfo(knjigaPP.daLiKnjigaPostoji(id,knjigaData.getAll()));
    }

    public KnjigaInfo addKnjiga(KreirajKnjiguCmd cmd){

        knjigaPP.ukupnaKolPozitivna(cmd);
        knjigaPP.daLiJeIsbnPrazan(cmd);

        int noviId = knjigaData.getAll().size() + 1;

        Knjiga novaKnjiga = KnjigaMapper.INSTANCE.toKnjiga(cmd,noviId);
        novaKnjiga.setDostupnaKolicina(cmd.getUkupnaKolicina());

        knjigaData.add(novaKnjiga);

        return KnjigaMapper.INSTANCE.toKnjigaInfo(novaKnjiga);
    }

    public KnjigaInfo updateKnjiga(int id, AzurirajKnjiguCmd cmd){

        KnjigaInfo info = new KnjigaInfo();

        info.setId(id);
        info.setIsbn(knjigaPP.daLiKnjigaPostoji(id,knjigaData.getAll()).getIsbn());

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
        Knjiga k = knjigaPP.daLiKnjigaPostoji(id,knjigaData.getAll());

        knjigaData.remove(id);
        return k;
    }
}
