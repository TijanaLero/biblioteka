package rs.biblioteka.biblioteka.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import rs.biblioteka.biblioteka.dto.KreirajZaduzenjeCmd;
import rs.biblioteka.biblioteka.dto.ZaduzenjeInfo;
import rs.biblioteka.biblioteka.dto.ZaduzenjeResult;
import rs.biblioteka.biblioteka.model.Zaduzenje;

import java.util.List;

@Mapper
public interface ZaduzenjeMapper {

    ZaduzenjeMapper INSTANCE = Mappers.getMapper(ZaduzenjeMapper.class);

    ZaduzenjeResult toZaduzenjeResult(Zaduzenje zaduzenje);

    List<ZaduzenjeResult> toZaduzenjeResultList(List<Zaduzenje> zaduzenjeList);

    ZaduzenjeInfo toZaduzenjeInfo(Zaduzenje zaduzenje);

    Zaduzenje toZaduzenje(KreirajZaduzenjeCmd cmd, int id);

}
