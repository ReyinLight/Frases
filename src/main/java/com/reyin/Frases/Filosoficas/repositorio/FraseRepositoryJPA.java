package com.reyin.Frases.Filosoficas.repositorio;

import com.reyin.Frases.Filosoficas.modelo.Frase;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

//@Primary
@Repository
public interface FraseRepositoryJPA extends FraseRepository, JpaRepository<Frase, Long> {

    @Query("SELECT f FROM Frase f WHERE " +
            "(:autor IS NULL OR f.autor LIKE %:autor%) AND " +
            "(:tag IS NULL OR f.categorias LIKE %:tag%) AND " +
            "(:valorMin IS NULL OR f.impacto >= :valorMin)")
    List<Frase> filtrarFrases(@Param("autor") String autor,
                              @Param("tag") String tag,
                              @Param("valorMin") Integer valorMin);

    // Métodos personalizados opcionales
//    List<Frase> findByAutorContainingIgnoreCase(String autor);
//    List<Frase> findByImpactoGreaterThanEqual(int impacto);
//    List<Frase> findByCategoriasContainingIgnoreCase(String categoria);


}
