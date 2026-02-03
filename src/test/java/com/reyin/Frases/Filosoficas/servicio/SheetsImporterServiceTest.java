package com.reyin.Frases.Filosoficas.servicio;

import com.reyin.Frases.Filosoficas.config.GoogleSheetsProperties;
import com.reyin.Frases.Filosoficas.modelo.Frase;
import com.reyin.Frases.Filosoficas.repositorio.FraseRepository;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;




@ExtendWith(MockitoExtension.class)
class SheetsImporterServiceTest {

    @Mock
    GoogleSheetsService googleSheetsService;
    @Mock
    FraseRepository fraseRepository;
    @Mock
    GoogleSheetsProperties googleSheetsProperties;

    @InjectMocks
    SheetsImporterService service;

    @Nested
    class importarDesdeHojaTest{

        @Test
        void importarDesdeHoja_unaFila_importaUna() throws Exception{

            when(googleSheetsProperties.getSpreadsheetId()).thenReturn("sheetId");
            when(googleSheetsProperties.getRango()).thenReturn("rango");

            List<List<Object>> filas = List.of(
                    List.of("Marco Aurelio", "5", "estoicismo", "10", "Texto")
            );

            when(googleSheetsService.leerDatos("sheetId", "rango")).thenReturn(filas);

            int resultado = service.importarDesdeHoja();

            assertEquals(1, resultado);
            verify(fraseRepository, times(1)).save(any(Frase.class));

        }

        @Test
        void importarDesdeHoja_multiplesFilas_importaMultiples() throws Exception{

            when(googleSheetsProperties.getSpreadsheetId()).thenReturn("sheetId");
            when(googleSheetsProperties.getRango()).thenReturn("rango");

            List<List<Object>> filas = List.of(
                    List.of("Marco Aurelio", "5", "estoicismo", "10", "Texto"),
                    List.of("Marco Aurelio", "5", "estoicismo", "10", "Texto")
            );

            when(googleSheetsService.leerDatos("sheetId", "rango")).thenReturn(filas);

            int resultado = service.importarDesdeHoja();

            assertEquals(2, resultado);
            verify(fraseRepository, times(2)).save(any(Frase.class));

        }

        @Test
        void importarDesdeHoja_filaConCuatroColumnas() throws Exception{
            when(googleSheetsProperties.getSpreadsheetId()).thenReturn("id");
            when(googleSheetsProperties.getRango()).thenReturn("rango");

            List<List<Object>> filas = List.of(
                    List.of("Marco Aurelio", "5", "estoicismo", "10")
            );

            when(googleSheetsService.leerDatos("id", "rango")).thenReturn(filas);


            int resultado = service.importarDesdeHoja();

            assertEquals(1,resultado);
            verify(fraseRepository).save(any(Frase.class));

        }
    }

    @Nested
    class SafeConvertTest{

        @Test
        void safeConvert_numeroValido() {
            int resultado = service.safeConvert("10");
            assertEquals(10, resultado);
        }
        @Test
        void safeConvert_espacios() {
            int resultado = service.safeConvert(" 7 ");
            assertEquals(7, resultado);
        }
        @Test
        void safeConvert_textoInvalido() {
            int resultado = service.safeConvert("abc");
            assertEquals(0, resultado);
        }
        @Test
        void safeConvert_null() {
            int resultado = service.safeConvert(null);
            assertEquals(0, resultado);
        }




    }

    @Test
    void respaldarEnSheets() throws Exception {

        when(googleSheetsProperties.getSpreadsheetId()).thenReturn("sheetId");
        when(googleSheetsProperties.getRango()).thenReturn("rango");

        Frase frase = new Frase();
        frase.setAutor("Marco");
        frase.setImpacto(5);
        frase.setCategorias("estoicismo");
        frase.setVistas(10);
        frase.setTexto("Texto");

        List<List<Object>> filas = List.of(
                List.of("Marco Aurelio", "5", "estoicismo", "10", "Texto")
        );

        when(fraseRepository.findAll()).thenReturn(List.of(frase));

        service.respaldarEnSheets();


        verify(googleSheetsService).escribirDatos(
                eq("sheetId"),
                eq("rango"),
                anyList()
        );

    }
}