package rs.biblioteka.biblioteka.unit.rest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import rs.biblioteka.biblioteka.dto.AzurirajClanaCmd;
import rs.biblioteka.biblioteka.dto.ClanInfo;
import rs.biblioteka.biblioteka.dto.ClanResult;
import rs.biblioteka.biblioteka.dto.KreirajClanaCmd;
import rs.biblioteka.biblioteka.exception.BusinessException;
import rs.biblioteka.biblioteka.model.TipClanarine;
import rs.biblioteka.biblioteka.rest.ClanController;
import rs.biblioteka.biblioteka.service.ClanService;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = ClanController.class)
public class ClanControllerTest {

    @MockitoBean
    private ClanService clanService;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getClanovi_vratiListu() throws Exception {

        List<ClanResult> clanovi = List.of(
                new ClanResult(1, "Tijana", "Lero", TipClanarine.STANDARD),
                new ClanResult(2, "Sara", "Radosavljevic", TipClanarine.PREMIUM)
        );

        when(clanService.getClanovi()).thenReturn(clanovi);

        mockMvc.perform(get("/clanovi"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].ime").value("Tijana"))
                .andExpect(jsonPath("$[0].prezime").value("Lero"))
                .andExpect(jsonPath("$[0].tipClanarine").value("STANDARD"))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].ime").value("Sara"))
                .andExpect(jsonPath("$[1].prezime").value("Radosavljevic"))
                .andExpect(jsonPath("$[1].tipClanarine").value("PREMIUM"));
    }

    @Test
    void getClan_vratiClana() throws Exception {

        ClanInfo info = new ClanInfo(1, "Tijana", "Lero", "tijana@gmail.com",LocalDate.of(2026, 3, 17),TipClanarine.STANDARD);

        when(clanService.getClan(anyInt())).thenReturn(info);

        mockMvc.perform(get("/clanovi/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.ime").value("Tijana"))
                .andExpect(jsonPath("$.prezime").value("Lero"))
                .andExpect(jsonPath("$.email").value("tijana@gmail.com"))
                .andExpect(jsonPath("$.datumUclanjenja").value("2026-03-17"))
                .andExpect(jsonPath("$.tipClanarine").value("STANDARD"));
    }

    @Test
    void kreirajClana_vratiCreated() throws Exception {

        KreirajClanaCmd cmd = new KreirajClanaCmd("Tijana", "Lero", "tijana@gmail.com", TipClanarine.STANDARD);

        ClanInfo info = new ClanInfo(1, "Tijana", "Lero", "tijana@gmail.com",LocalDate.now(),TipClanarine.STANDARD);

        when(clanService.addClan(any(KreirajClanaCmd.class))).thenReturn(info);

        mockMvc.perform(post("/clanovi")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cmd)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.ime").value("Tijana"))
                .andExpect(jsonPath("$.prezime").value("Lero"))
                .andExpect(jsonPath("$.email").value("tijana@gmail.com"))
                .andExpect(jsonPath("$.tipClanarine").value("STANDARD"));
    }

    @Test
    void kreirajClana_validacijaPadne() throws Exception {

        KreirajClanaCmd cmd = new KreirajClanaCmd("", "Lero", "tijana@gmail.com", TipClanarine.STANDARD);

        mockMvc.perform(post("/clanovi")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cmd)))
                .andExpect(status().isUnprocessableContent())
                .andExpect(jsonPath("$.poruka").exists())
                .andExpect(jsonPath("$.vrijeme").exists());
    }

    @Test
    void kreirajClana_bacaPoslovniIzuzetak() throws Exception {

        KreirajClanaCmd cmd = new KreirajClanaCmd("Tijana", "Lero", "tijana@gmail.com", TipClanarine.STANDARD);

        when(clanService.addClan(any(KreirajClanaCmd.class))).thenThrow(new BusinessException(400, "Email već postoji"));

        mockMvc.perform(post("/clanovi")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cmd)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.poruka").value("Email već postoji"))
                .andExpect(jsonPath("$.vrijeme").exists());
    }

    @Test
    void updateClan_vratiOk() throws Exception {

        AzurirajClanaCmd cmd = new AzurirajClanaCmd("NovoIme", "NovoPrezime", "noviemail@gmail.com", TipClanarine.STANDARD);

        ClanInfo info = new ClanInfo(1, "NovoIme", "NovoPrezime", "noviemail@gmail.com", LocalDate.of(2026, 3, 17), TipClanarine.PREMIUM);

        when(clanService.updateClan(anyInt(), any(AzurirajClanaCmd.class))).thenReturn(info);

        mockMvc.perform(patch("/clanovi/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cmd)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.ime").value("NovoIme"))
                .andExpect(jsonPath("$.prezime").value("NovoPrezime"))
                .andExpect(jsonPath("$.email").value("noviemail@gmail.com"))
                .andExpect(jsonPath("$.datumUclanjenja").value("2026-03-17"))
                .andExpect(jsonPath("$.tipClanarine").value("PREMIUM"));
    }

    @Test
    void deleteClan_vratiNoContent() throws Exception {

        doNothing().when(clanService).deleteClan(anyInt());

        mockMvc.perform(delete("/clanovi/1"))
                .andExpect(status().isNoContent());

        verify(clanService).deleteClan(1);
    }

    @Test
    void updateClan_bacaExceptionZaNepostojeciId() throws Exception {

        AzurirajClanaCmd cmd = new AzurirajClanaCmd("NovoIme", "NovoPrezime", "noviemail@gmail.com", TipClanarine.STANDARD);

        when(clanService.updateClan(anyInt(), any(AzurirajClanaCmd.class))).thenThrow(new BusinessException(404, "Clan nije pronadjen"));

        mockMvc.perform(patch("/clanovi/5")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cmd)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.poruka").value("Clan nije pronadjen"))
                .andExpect(jsonPath("$.vrijeme").exists());
    }

    @Test
    void deleteClan_bacaExceptionZaNepostojeciId() throws Exception {

        doThrow(new BusinessException(404, "Clan nije pronadjen"))
                .when(clanService)
                .deleteClan(anyInt());

        mockMvc.perform(delete("/clanovi/5"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.poruka").value("Clan nije pronadjen"))
                .andExpect(jsonPath("$.vrijeme").exists());

        verify(clanService).deleteClan(5);
    }
}


