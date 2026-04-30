package rs.biblioteka.biblioteka.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import rs.biblioteka.biblioteka.data.ZaduzenjeData;
import rs.biblioteka.biblioteka.dto.KnjigaInfo;
import rs.biblioteka.biblioteka.dto.KnjigaResult;
import rs.biblioteka.biblioteka.dto.ZaduzenjeInfo;
import rs.biblioteka.biblioteka.dto.ZaduzenjeResult;
import rs.biblioteka.biblioteka.mapper.KnjigaMapper;
import rs.biblioteka.biblioteka.mapper.ZaduzenjeMapper;
import rs.biblioteka.biblioteka.validation.ZaduzenjePP;

import java.util.List;

@Slf4j
@Service
public class ZaduzenjeService {

    @Autowired
    private ZaduzenjeData zaduzenjeData;

    @Autowired
    private ZaduzenjePP zaduzenjePP;

    public List<ZaduzenjeResult> getZaduzenja(){
        return ZaduzenjeMapper.INSTANCE.toZaduzenjeResultList(zaduzenjeData.getAll());
    }

    public ZaduzenjeInfo getZaduzenje(int id){

        return ZaduzenjeMapper.INSTANCE.toZaduzenjeInfo(zaduzenjePP.daLiZaduzenjePostoji(id,zaduzenjeData.getAll()));
    }
}
