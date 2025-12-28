package toDo.toDo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import toDo.toDo.model.ListaModel;

public interface ListaRepository extends JpaRepository<ListaModel,Integer> {
}
