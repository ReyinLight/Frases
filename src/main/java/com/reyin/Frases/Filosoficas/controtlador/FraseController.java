package com.reyin.Frases.Filosoficas.controtlador;

import com.reyin.Frases.Filosoficas.modelo.Frase;
import com.reyin.Frases.Filosoficas.servicio.FraseService;
import com.reyin.Frases.Filosoficas.servicio.SheetsImporterService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/frases")
public class FraseController {

    private final FraseService fraseService;
    private final SheetsImporterService sheetsImporterService;

    public FraseController(FraseService fraseService, SheetsImporterService sheetsImporterService) {
        this.fraseService = fraseService;
        this.sheetsImporterService = sheetsImporterService;
    }


    @GetMapping
    public ResponseEntity<List<Frase>> obtenerTodas(){
        return ResponseEntity.ok(fraseService.obtenerTodas());
    }

    @GetMapping("/aleatoria")
    public ResponseEntity<Frase> aleatoria(){
        return ResponseEntity.ok(fraseService.obtenerAleatoria());
    }

    @GetMapping("/importar")
    public ResponseEntity<String> importarDesdeSheets() throws Exception{
        int cantidad = sheetsImporterService.importarDesdeHoja();
        return ResponseEntity.ok("Importadas: " + cantidad);
    }

    @GetMapping("/filtrar")
    public List<Frase> filtrar(
            @RequestParam(required = false) String autor,
            @RequestParam(required = false) String tag,
            @RequestParam(required = false) Integer valorMin) {

        return fraseService.filtrarFrases(autor, tag, valorMin);
    }


    @GetMapping("/pruebaNas")
    public Frase pruebaNas() throws Exception {
        Frase frase = null;
        sheetsImporterService.importarDesdeHoja();

        return frase;
    }


    @PostMapping("/agregar")
    public ResponseEntity<String> agregar(@RequestBody Frase frase){
        fraseService.guardar(frase);
        return ResponseEntity.status(HttpStatus.CREATED).body("Se agregó la frase " + frase.toString());
    }

    @PutMapping("/exportar")
    public ResponseEntity<String> exportar() throws Exception {
        sheetsImporterService.respaldarEnSheets();
        return ResponseEntity.status(HttpStatus.OK).body("Se respaldó en la nube");

    }






    /*
    @GetMapping("/leer")
    public List<List<Object>> leerDatos(
            @RequestParam String spreadsheetId,
            @RequestParam String rango) throws Exception {
        return sheetsService.leerDatos(spreadsheetId, rango);
    }

    @PostMapping("/escribir")
    public String escribirDatos(
            @RequestParam String spreadsheetId,
            @RequestParam String rango,
            @RequestBody List<List<Object>> valores) throws Exception {
        sheetsService.escribirDatos(spreadsheetId, rango, valores);
        return "Datos escritos correctamente";
    }


    @PostMapping("/agregar")
    public String agregarAlFinal(
            @RequestParam String spreadsheetId,
            @RequestParam String hoja,
            @RequestBody List<List<Object>> valores) throws Exception {
        sheetsService.agregarAlFinal(spreadsheetId, hoja, valores);
        return "Datos agregados al final correctamente";
    }

     */

}
