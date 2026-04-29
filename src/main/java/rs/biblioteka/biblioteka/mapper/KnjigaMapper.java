package rs.biblioteka.biblioteka.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import rs.biblioteka.biblioteka.dto.KnjigaInfo;
import rs.biblioteka.biblioteka.dto.KnjigaResult;
import rs.biblioteka.biblioteka.dto.KreirajKnjiguCmd;
import rs.biblioteka.biblioteka.model.Knjiga;

import java.util.List;

@Mapper
public interface KnjigaMapper {

    KnjigaMapper INSTANCE = Mappers.getMapper(KnjigaMapper.class);

    Knjiga toKnjiga(KreirajKnjiguCmd cmd, int id);

    KnjigaInfo toKnjigaInfo(Knjiga knjiga);

    KnjigaResult toKnjigaResult(Knjiga knjiga);

    List<KnjigaResult> toKnjigaResultList(List<Knjiga> knjigaList);

}
