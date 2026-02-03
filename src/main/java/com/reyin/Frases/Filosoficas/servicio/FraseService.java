package com.reyin.Frases.Filosoficas.servicio;

import com.reyin.Frases.Filosoficas.modelo.Frase;
import com.reyin.Frases.Filosoficas.repositorio.FraseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
public class FraseService {

    private final FraseRepository fraseRepository;
    private final Random random = new Random();

    public FraseService(FraseRepository fraseRepository) {
        this.fraseRepository = fraseRepository;
    }

    public List<Frase> obtenerTodas(){
        return fraseRepository.findAll();
    }

    public Optional<Frase> obtenerPorId(Long id){
        return fraseRepository.findById(id);
    }

    public Frase guardar(Frase frase){
        return fraseRepository.save(frase);
    }

    public void eliminar(Long id){
        fraseRepository.deleteById(id);
    }

    public Frase obtenerAleatoria(){
        List<Frase> frases = fraseRepository.findAll();
        return frases.isEmpty()
                ? null
                : frases.get(random.nextInt(frases.size()));
    }


    public List<Frase> filtrarFrases(String autor, String tag, Integer valorMin) {
        return fraseRepository.filtrarFrases(autor, tag, valorMin);
    }


    /*
    public List<Frase> filtrarPorAutor(String autor) {
        return fraseRepository.findByAutorContainingIgnoreCase(autor);
    }

    public List<Frase> filtrarPorImpactoMinimo(int impacto) {
        return fraseRepository.findByImpactoGreaterThanEqual(impacto);
    }

    public List<Frase> filtrarPorCategoria(String categoria) {
        return fraseRepository.findByCategoriasContainingIgnoreCase(categoria);
    }
    */

}
