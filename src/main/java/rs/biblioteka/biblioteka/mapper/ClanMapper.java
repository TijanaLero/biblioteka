package rs.biblioteka.biblioteka.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;
import rs.biblioteka.biblioteka.dto.AzurirajClanaCmd;
import rs.biblioteka.biblioteka.dto.ClanInfo;
import rs.biblioteka.biblioteka.dto.ClanResult;
import rs.biblioteka.biblioteka.dto.KreirajClanaCmd;
import rs.biblioteka.biblioteka.model.Clan;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface ClanMapper {

    ClanMapper INSTANCE = Mappers.getMapper(ClanMapper.class);

    Clan toClan(KreirajClanaCmd cmd, int id, LocalDate datumUclanjenja);

    ClanInfo toClanInfo(Clan clan);

    ClanResult toClanResult(Clan clan);

    List<ClanResult> toClanResultList(List<Clan> clanList);

    Clan updateClanFromCmd(AzurirajClanaCmd cmd, @MappingTarget Clan clan);
}
