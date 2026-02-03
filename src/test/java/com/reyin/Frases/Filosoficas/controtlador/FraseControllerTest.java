package com.reyin.Frases.Filosoficas.controtlador;

import com.reyin.Frases.Filosoficas.modelo.Frase;
import com.reyin.Frases.Filosoficas.servicio.FraseService;
import com.reyin.Frases.Filosoficas.servicio.SheetsImporterService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;



@WebMvcTest(FraseController.class)
class FraseControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    FraseService fraseService;

    @MockitoBean
    SheetsImporterService sheetsImporterService;


    @Test
    void obtenerTodas_retorna200() throws Exception{
        when(fraseService.obtenerTodas()).thenReturn(List.of());

        mockMvc.perform(get("/api/frases"))
                .andExpect(status().isOk());
    }

    @Test
    void aleatoria_retorna200() throws Exception {
        when(fraseService.obtenerAleatoria()).thenReturn(null);

        mockMvc.perform(get("/api/frases/aleatoria"))
                .andExpect(status().isOk());
    }

    @Test
    void filtrar_retorna200() throws Exception {
        when(fraseService.filtrarFrases(null, null, null))
                .thenReturn(List.of());

        mockMvc.perform(get("/api/frases/filtrar"))
                .andExpect(status().isOk());
    }


    @Test
    void agregar_retorna201() throws Exception {
        Frase frase = new Frase();

        mockMvc.perform(post("/api/frases/agregar")
                        .contentType(String.valueOf(MediaType.APPLICATION_JSON))
                        .content("{}"))
                .andExpect(status().isCreated());
    }


}