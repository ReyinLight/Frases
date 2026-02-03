package com.reyin.Frases.Filosoficas.repositorio;

import com.reyin.Frases.Filosoficas.modelo.Frase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

public interface FraseRepository {

    <S extends Frase> S save(S frase);

    List<Frase> findAll();

    Optional<Frase> findById(Long id);

    void deleteById(Long id);

    List<Frase> filtrarFrases(String autor, String tag, Integer valorMin);


}
