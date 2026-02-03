package com.reyin.Frases.Filosoficas.servicio;

import com.google.api.client.util.Value;
import com.reyin.Frases.Filosoficas.config.GoogleSheetsProperties;
import com.reyin.Frases.Filosoficas.dto.FrasesSheetDTO;
import com.reyin.Frases.Filosoficas.modelo.Frase;
import com.reyin.Frases.Filosoficas.repositorio.FraseRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SheetsImporterService {

    private final GoogleSheetsService googleSheetsService;
    private final FraseRepository fraseRepository;
    GoogleSheetsProperties googleSheetsProperties;

//    private static final String SPREADSHEET_ID = "1Jwte0B7Vilqm3D1HUqlvalzbnmQHw45I-2A_DW8k6fY";
//    private static final String RANGO = "Principios filosoficos!A2:E";


    public SheetsImporterService(GoogleSheetsService googleSheetsService, FraseRepository fraseRepository, GoogleSheetsProperties googleSheetsProperties) {
        this.googleSheetsService = googleSheetsService;
        this.fraseRepository = fraseRepository;
        this.googleSheetsProperties = googleSheetsProperties;
    }

    public int importarDesdeHoja() throws Exception {
        List<List<Object>> filas = googleSheetsService.leerDatos(
                googleSheetsProperties.getSpreadsheetId(),
                googleSheetsProperties.getRango()
        );


        // Primera fila de encabezado
        int importadas = 0;
        for (int i = 0; i < filas.size(); i++) {

            List<Object> fila = new ArrayList<>(filas.get(i));
            while(fila.size() < 5) {
                fila.add("");
            }

            FrasesSheetDTO dto = new FrasesSheetDTO();
            dto.setAutor(fila.get(0).toString());
            dto.setValor(safeConvert(fila.get(1).toString()));
            dto.setTag(fila.get(2).toString());
            dto.setVistas(safeConvert(fila.get(3).toString()));
            dto.setDescripcion(fila.get(4).toString());

            Frase frase = dto.toFrase();
            fraseRepository.save(frase);
            importadas++;

        }

        return importadas;

    }

    public int safeConvert(Object valor){
        try{
            return Integer.parseInt(valor.toString().trim());
        }catch(Exception e){
            return 0;
        }
    }

    public void respaldarEnSheets() throws Exception {
        // Obtener frases de memoria
        List<Frase> frases = fraseRepository.findAll();

        // Convertir a DTO
        List<FrasesSheetDTO> dtos = frases.stream()
                        .map(FrasesSheetDTO::fromFrase)
                        .toList();


        /*List<FrasesSheetDTO> dtos = frases.stream()
                .map(f ->
                    FrasesSheetDTO.builder()
                            .autor(f.getAutor())
                            .valor(f.getImpacto())
                            .vistas(f.getVistas())
                            .descripcion(f.getTexto())
                            .build())
                .toList();*/

        // Convertir a lista de objetos
        List<List<Object>> valores = new ArrayList<>();

        for(FrasesSheetDTO dto : dtos){
            List<Object> fila = new ArrayList<>();
            fila.add(dto.getAutor());
            fila.add(dto.getValor());
            fila.add(dto.getTag());
            fila.add(dto.getVistas());
            fila.add(dto.getDescripcion());
            valores.add(fila);
        }

        googleSheetsService.escribirDatos(googleSheetsProperties.getSpreadsheetId(),
                googleSheetsProperties.getRango(),valores);
    }
}
