package com.reyin.Frases.Filosoficas.repositorio;

import com.reyin.Frases.Filosoficas.modelo.Frase;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
@Primary
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class FraseRepositoryLocal implements FraseRepository{

    List<Frase> frases = new ArrayList<>();

    @Override
    public <S extends Frase> S save(S frase) {
        frases.add(frase);
        return frase;
    }

    @Override
    public List<Frase> findAll() {
        return frases;
    }

    @Override
    public Optional<Frase> findById(Long id) {
        Optional<Frase> encontrada = frases.stream()
                .filter(f -> Objects.equals(f.getId(), id))
                .findFirst();

        return encontrada;
    }

    @Override
    public void deleteById(Long id) {
        frases.removeIf(f -> Objects.equals(f.getId(), id));
    }

    @Override
    public List<Frase> filtrarFrases(String autor, String tag, Integer valorMin) {
        return null;
    }
}
