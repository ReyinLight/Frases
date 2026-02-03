package com.reyin.Frases.Filosoficas.dto;

import com.reyin.Frases.Filosoficas.modelo.Frase;
import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class FrasesSheetDTO {

    public String autor;
    public Integer valor;
    public String tag;
    public Integer vistas;
    public String descripcion;

    public Frase toFrase() {
        Frase f = new Frase();
        f.setAutor(autor);
        f.setImpacto(valor);
        f.setCategorias(tag);
        f.setVistas(vistas);
        f.setTexto(descripcion);
        //f.setNotasPersonales(null); // por ahora
        return f;
    }

    static public FrasesSheetDTO fromFrase(Frase f){
        FrasesSheetDTO dto = new FrasesSheetDTO();

        dto.setAutor(f.getAutor());
        dto.setValor(f.getImpacto());
        dto.setTag(f.getCategorias());
        dto.setVistas(f.getVistas());
        dto.setDescripcion(f.getTexto());

        return dto;
    }

}
