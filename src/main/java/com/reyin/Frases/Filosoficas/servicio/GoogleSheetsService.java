package com.reyin.Frases.Filosoficas.servicio;


import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.SheetsScopes;
import com.google.api.services.sheets.v4.model.ValueRange;
import com.google.auth.Credentials;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.auth.oauth2.GoogleCredentials;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

@Service
public class GoogleSheetsService {

    private static final String APPLICATION_NAME = "Google Sheets App";
    private static final JsonFactory JSON_FACTORY = GsonFactory.getDefaultInstance();

    private Sheets sheetsService;

    public GoogleSheetsService(){
        try{
            InputStream in = getClass().getClassLoader().getResourceAsStream("credentials.json");

            GoogleCredentials credentials = GoogleCredentials.fromStream(in)
                    .createScoped(Collections.singleton(SheetsScopes.SPREADSHEETS));

            this.sheetsService = new Sheets.Builder(
                    GoogleNetHttpTransport.newTrustedTransport(),
                    JSON_FACTORY,
                    new HttpCredentialsAdapter(credentials))
                    .setApplicationName(APPLICATION_NAME)
                    .build();


        } catch (Exception e) {
            throw new RuntimeException("Error al iniciar el servicio de Google Sheets", e);
        }
    }


    public List<List<Object>> leerDatos(String spreadsheetId, String rango) throws Exception {
        ValueRange response = sheetsService.spreadsheets().values()
                .get(spreadsheetId, rango)
                .execute();
        return response.getValues();
    }

    public void escribirDatos (String spreadsheetID, String rango, List<List<Object>> valores) throws Exception{
        ValueRange body = new ValueRange().setValues(valores);
        sheetsService.spreadsheets().values()
                .update(spreadsheetID, rango, body)
                .setValueInputOption("RAW")
                .execute();
    }


    public void agregarAlFinal(String spreadsheetId, String hoja, List<List<Object>> valores) throws Exception {
        String rangoLectura = hoja + "!A:A"; // lee solo la columna A para contar filas
        List<List<Object>> existentes = leerDatos(spreadsheetId, rangoLectura);
        int ultimaFila = (existentes != null) ? existentes.size() + 1 : 1;
        String nuevoRango = hoja + "!A" + ultimaFila;
        escribirDatos(spreadsheetId, nuevoRango, valores);
    }


}
