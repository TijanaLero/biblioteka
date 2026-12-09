package rs.biblioteka.biblioteka.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import rs.biblioteka.biblioteka.data.KnjigaData;
import rs.biblioteka.biblioteka.data.ZaduzenjeData;
import rs.biblioteka.biblioteka.dto.AzurirajKnjiguCmd;
import rs.biblioteka.biblioteka.dto.KnjigaInfo;
import rs.biblioteka.biblioteka.dto.KnjigaResult;
import rs.biblioteka.biblioteka.dto.KreirajKnjiguCmd;
import rs.biblioteka.biblioteka.mapper.KnjigaMapper;
import rs.biblioteka.biblioteka.model.Knjiga;
import rs.biblioteka.biblioteka.validation.KnjigaPP;

import java.util.List;

@Slf4j
@Service
public class KnjigaService {

    @Autowired
    private KnjigaData knjigaData;

    @Autowired
    private KnjigaPP knjigaPP;

    @Autowired
    private ZaduzenjeData zaduzenjeData;

    public List<KnjigaResult> getKnjige(){
        return KnjigaMapper.INSTANCE.toKnjigaResultList(knjigaData.getAll());
    }

    public KnjigaInfo getKnjiga(int id){

        Knjiga knjiga = knjigaData.getById(id);
        knjigaPP.daLiKnjigaPostoji(knjiga);

        return KnjigaMapper.INSTANCE.toKnjigaInfo(knjiga);
    }

    public KnjigaInfo addKnjiga(KreirajKnjiguCmd cmd){

        knjigaPP.ukupnaKolPozitivna(cmd);
        knjigaPP.daLiJeIsbnPrazan(cmd);
        knjigaPP.daLiIsbnPostoji(cmd.getIsbn(), knjigaData.getAll());

        int noviId = knjigaData.getAll().size() + 1;

        Knjiga novaKnjiga = KnjigaMapper.INSTANCE.toKnjiga(cmd,noviId);
        novaKnjiga.setDostupnaKolicina(cmd.getUkupnaKolicina());

        knjigaData.add(novaKnjiga);

        log.info("Knjiga kreirana sa ID: "+noviId);
        return KnjigaMapper.INSTANCE.toKnjigaInfo(novaKnjiga);
    }

    public KnjigaInfo updateKnjiga(int id, AzurirajKnjiguCmd cmd){

        KnjigaInfo info = new KnjigaInfo();

        info.setId(id);

        Knjiga k = knjigaData.getById(id);
        knjigaPP.daLiKnjigaPostoji(k);

        info.setIsbn(k.getIsbn());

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

        log.info("Knjiga sa ID: "+ info.getId()+" azurirana!");
        return info;
    }

    public Knjiga deleteKnjiga(int id){

        Knjiga k = knjigaData.getById(id);
        knjigaPP.daLiKnjigaPostoji(k);

        knjigaPP.knjigaJeZaduzena(k,zaduzenjeData.getAll());

        knjigaData.remove(id);
        log.info("Knjiga sa ID: "+ k.getId()+" obrisana!");
        return k;
    }
}
