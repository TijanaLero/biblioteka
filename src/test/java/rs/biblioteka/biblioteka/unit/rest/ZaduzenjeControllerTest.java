package rs.biblioteka.biblioteka.unit.rest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import rs.biblioteka.biblioteka.dto.KreirajZaduzenjeCmd;
import rs.biblioteka.biblioteka.dto.ZaduzenjeInfo;
import rs.biblioteka.biblioteka.dto.ZaduzenjeResult;
import rs.biblioteka.biblioteka.exception.BusinessException;
import rs.biblioteka.biblioteka.model.StatusZaduzenja;
import rs.biblioteka.biblioteka.rest.ZaduzenjeController;
import rs.biblioteka.biblioteka.service.ZaduzenjeService;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = ZaduzenjeController.class)
public class ZaduzenjeControllerTest {

    @MockitoBean
    private ZaduzenjeService zaduzenjeService;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getZaduzenja_vratiListu() throws Exception {

        List<ZaduzenjeResult> zaduzenja = List.of(
                new ZaduzenjeResult(1,1,1,LocalDate.of(2026, 5, 1),StatusZaduzenja.AKTIVNO),
                new ZaduzenjeResult(2,2,2,LocalDate.of(2026, 5, 2),StatusZaduzenja.VRACENO)
        );

        when(zaduzenjeService.getZaduzenja()).thenReturn(zaduzenja);

        mockMvc.perform(get("/zaduzenja"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].knjigaId").value(1))
                .andExpect(jsonPath("$[0].clanId").value(1))
                .andExpect(jsonPath("$[0].datumZaduzenja").value("2026-05-01"))
                .andExpect(jsonPath("$[0].statusZaduzenja").value("AKTIVNO"))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].knjigaId").value(2))
                .andExpect(jsonPath("$[1].clanId").value(2))
                .andExpect(jsonPath("$[1].datumZaduzenja").value("2026-05-02"))
                .andExpect(jsonPath("$[1].statusZaduzenja").value("VRACENO"));
    }

    @Test
    void getZaduzenje_vratiZaduzenje() throws Exception {

        ZaduzenjeInfo info = new ZaduzenjeInfo(1,1,1,LocalDate.of(2026, 5, 1),LocalDate.of(2026, 5, 15),null, StatusZaduzenja.AKTIVNO);

        when(zaduzenjeService.getZaduzenje(anyInt())).thenReturn(info);

        mockMvc.perform(get("/zaduzenja/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.knjigaId").value(1))
                .andExpect(jsonPath("$.clanId").value(1))
                .andExpect(jsonPath("$.datumZaduzenja").value("2026-05-01"))
                .andExpect(jsonPath("$.rokVracanja").value("2026-05-15"))
                .andExpect(jsonPath("$.statusZaduzenja").value("AKTIVNO"));
    }

    @Test
    void kreirajZaduzenje_vratiCreated() throws Exception {

        KreirajZaduzenjeCmd cmd = new KreirajZaduzenjeCmd(1, 1);

        ZaduzenjeInfo info = new ZaduzenjeInfo(1,1,1,LocalDate.now(),LocalDate.now().plusDays(14),null, StatusZaduzenja.AKTIVNO);

        when(zaduzenjeService.addZaduzenje(any(KreirajZaduzenjeCmd.class))).thenReturn(info);

        mockMvc.perform(post("/zaduzenja")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cmd)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.knjigaId").value(1))
                .andExpect(jsonPath("$.clanId").value(1))
                .andExpect(jsonPath("$.statusZaduzenja").value("AKTIVNO"));
    }

    @Test
    void kreirajZaduzenje_validacijaPadne() throws Exception {

        KreirajZaduzenjeCmd cmd = new KreirajZaduzenjeCmd(null, 1);

        mockMvc.perform(post("/zaduzenja")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cmd)))
                .andExpect(status().isUnprocessableContent())
                .andExpect(jsonPath("$.poruka").exists())
                .andExpect(jsonPath("$.vrijeme").exists());
    }

    @Test
    void kreirajZaduzenje_bacaPoslovniIzuzetak() throws Exception {

        KreirajZaduzenjeCmd cmd = new KreirajZaduzenjeCmd(1, 1);

        when(zaduzenjeService.addZaduzenje(any(KreirajZaduzenjeCmd.class)))
                .thenThrow(new BusinessException(400, "Nema dostupnih kopija"));

        mockMvc.perform(post("/zaduzenja")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cmd)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.poruka").value("Nema dostupnih kopija"))
                .andExpect(jsonPath("$.vrijeme").exists());
    }

    @Test
    void updateZaduzenje_vratiOk() throws Exception {

        ZaduzenjeInfo info = new ZaduzenjeInfo(1,1,1,LocalDate.of(2026, 5, 1),LocalDate.of(2026, 5, 15),LocalDate.of(2026, 5, 10), StatusZaduzenja.VRACENO);

        when(zaduzenjeService.updateZaduzenje(anyInt())).thenReturn(info);

        mockMvc.perform(patch("/zaduzenja/1/vrati"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.statusZaduzenja").value("VRACENO"))
                .andExpect(jsonPath("$.datumVracanja").value("2026-05-10"));
    }

    @Test
    void updateZaduzenje_bacaPoslovniIzuzetak() throws Exception {

        when(zaduzenjeService.updateZaduzenje(anyInt()))
                .thenThrow(new BusinessException(400, "Knjiga je vec vracena"));

        mockMvc.perform(patch("/zaduzenja/1/vrati"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.poruka").value("Knjiga je vec vracena"))
                .andExpect(jsonPath("$.vrijeme").exists());
    }
}
