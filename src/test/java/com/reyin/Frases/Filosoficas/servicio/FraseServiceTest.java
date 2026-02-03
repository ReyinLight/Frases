package com.reyin.Frases.Filosoficas.servicio;

import com.reyin.Frases.Filosoficas.modelo.Frase;
import com.reyin.Frases.Filosoficas.repositorio.FraseRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class FraseServiceTest {


    @Mock
    FraseRepository fraseRepository;

    @InjectMocks
    FraseService fraseService;


    @Test
    void obtenerTodas_llamaFindAll() {
        when(fraseRepository.findAll()).thenReturn(List.of());

        fraseService.obtenerTodas();

        verify(fraseRepository).findAll();
    }


    @Test
    void obtenerPorId_Test() {

        Long id = 1L;

        when(fraseRepository.findById(id)).thenReturn(Optional.empty());

        fraseService.obtenerPorId(id);

        verify(fraseRepository).findById(id);

    }

    @Test
    void guardar_Test() {

        Frase frase = new Frase();

        when(fraseRepository.save(frase)).thenReturn(new Frase());

        fraseService.guardar(frase);

        verify(fraseRepository).save(frase);

    }

    @Test
    void eliminar_Test() {

        Long id = 1L;

        fraseService.eliminar(id);

        verify(fraseRepository).deleteById(id);
    }

    @Test
    void obtenerAleatoria_listaVacia() {

        when(fraseRepository.findAll()).thenReturn(List.of());

        Frase frase = fraseService.obtenerAleatoria();

        assertNull(frase);
        verify(fraseRepository).findAll();
    }

    @Test
    void obtenerAleatoria_listaNoVacia() {
        Frase f1 = new Frase();
        Frase f2 = new Frase();

        when(fraseRepository.findAll()).thenReturn(List.of(f1, f2));

        Frase resultado = fraseService.obtenerAleatoria();

        assertTrue(List.of(f1,f2).contains(resultado));

    }

    @Test
    void filtrarFrases() {

        String autor = "Marco Aurelio";
        String tag = "estoicismo";
        Integer valorMin = 5;

        when(fraseRepository.filtrarFrases(autor, tag, valorMin))
                .thenReturn(List.of());

        fraseService.filtrarFrases(autor, tag, valorMin);

        verify(fraseRepository).filtrarFrases(autor, tag, valorMin);
    }
}