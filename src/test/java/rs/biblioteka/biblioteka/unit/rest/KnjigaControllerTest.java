package rs.biblioteka.biblioteka.unit.rest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import rs.biblioteka.biblioteka.dto.KnjigaInfo;
import rs.biblioteka.biblioteka.dto.KnjigaResult;
import rs.biblioteka.biblioteka.dto.KreirajKnjiguCmd;
import rs.biblioteka.biblioteka.exception.BusinessException;
import rs.biblioteka.biblioteka.rest.KnjigaController;
import rs.biblioteka.biblioteka.service.KnjigaService;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = KnjigaController.class)
public class KnjigaControllerTest {

    @MockitoBean
    private KnjigaService knjigaService;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getKnjige_vratiListu() throws Exception{

        List<KnjigaResult> knjige = List.of(
                new KnjigaResult(1,"naslov1","autor1","zanr1",10),
                new KnjigaResult(2,"naslov2","autor2","zanr2",15)
        );

        when(knjigaService.getKnjige()).thenReturn(knjige);

        mockMvc.perform(get("/knjige"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].naslov").value("naslov1"))
                .andExpect(jsonPath("$[0].autor").value("autor1"))
                .andExpect(jsonPath("$[0].zanr").value("zanr1"))
                .andExpect(jsonPath("$[0].dostupnaKolicina").value(10))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].naslov").value("naslov2"))
                .andExpect(jsonPath("$[1].autor").value("autor2"))
                .andExpect(jsonPath("$[1].zanr").value("zanr2"))
                .andExpect(jsonPath("$[1].dostupnaKolicina").value(15));
    }

    @Test
    void getKnjigu_vratiKnjigu() throws Exception{

        KnjigaInfo info = new KnjigaInfo(1,"naslov","autor","isbn",2000,"zanr",5,5);

        when(knjigaService.getKnjiga(anyInt())).thenReturn(info);

        mockMvc.perform(get("/knjige/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.naslov").value("naslov"))
                .andExpect(jsonPath("$.autor").value("autor"))
                .andExpect(jsonPath("$.isbn").value("isbn"))
                .andExpect(jsonPath("$.godinaIzdanja").value(2000))
                .andExpect(jsonPath("$.zanr").value("zanr"))
                .andExpect(jsonPath("$.ukupnaKolicina").value(5))
                .andExpect(jsonPath("$.dostupnaKolicina").value(5));
    }

    @Test
    void kreirajKnjigu_vratiCreated() throws Exception{

        KreirajKnjiguCmd cmd = new KreirajKnjiguCmd("naslov","autor","isbn", 2000, "zanr", 10);

        KnjigaInfo info = new KnjigaInfo(1, "naslov","autor","isbn", 2000, "zanr", 10, 10);

        when(knjigaService.addKnjiga(any(KreirajKnjiguCmd.class))).thenReturn(info);

        mockMvc.perform(post("/knjige")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cmd)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.naslov").value("naslov"))
                .andExpect(jsonPath("$.autor").value("autor"))
                .andExpect(jsonPath("$.isbn").value("isbn"))
                .andExpect(jsonPath("$.godinaIzdanja").value(2000))
                .andExpect(jsonPath("$.zanr").value("zanr"))
                .andExpect(jsonPath("$.ukupnaKolicina").value(10))
                .andExpect(jsonPath("$.dostupnaKolicina").value(10));

    }

    @Test
    void kreirajKnjigu_validacijaPadne() throws Exception{

        KreirajKnjiguCmd cmd = new KreirajKnjiguCmd(null,"autor","isbn", 2000, "zanr", 10);

        mockMvc.perform(post("/knjige")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cmd)))
                .andExpect(status().isUnprocessableContent())
                .andExpect(jsonPath("$.poruka").exists())
                .andExpect(jsonPath("$.vrijeme").exists());

    }

    @Test
    void kreirajKnjigu_bacaPoslovniIzuzetak() throws Exception{

        KreirajKnjiguCmd cmd = new KreirajKnjiguCmd("naslov","autor","isbn", 2000, "zanr", 10);

        when(knjigaService.addKnjiga(any(KreirajKnjiguCmd.class)))
                .thenThrow(new BusinessException(400, "ISBN već postoji"));

        mockMvc.perform(post("/knjige")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cmd)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.poruka").value("ISBN već postoji"))
                .andExpect(jsonPath("$.vrijeme").exists());
    }

}
