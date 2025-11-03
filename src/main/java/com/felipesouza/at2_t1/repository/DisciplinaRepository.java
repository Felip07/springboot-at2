package com.felipesouza.at2_t1.repository;

import com.felipesouza.at2_t1.model.Disciplina;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class DisciplinaRepository {
    private final Map<Long, Disciplina> disciplinas = new HashMap<>();

    public DisciplinaRepository() {
        disciplinas.put(1L, new Disciplina(1L, "Desenvolvimento Web", "Prof. Carlos"));
        disciplinas.put(2L, new Disciplina(2L, "Banco de Dados", "Profa. Marina"));
    }

    public List<Disciplina> findAll() {
        return new ArrayList<>(disciplinas.values());
    }

    public Disciplina findById(Long id) {
        return disciplinas.get(id);
    }

    public Disciplina save(Disciplina disciplina) {
        long id = disciplinas.size() + 1L;
        disciplina.setId(id);
        disciplinas.put(id, disciplina);
        return disciplina;
    }
}
