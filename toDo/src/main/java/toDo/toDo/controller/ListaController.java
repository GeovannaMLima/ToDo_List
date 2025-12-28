package toDo.toDo.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import toDo.toDo.dto.ListaRecordDto;
import toDo.toDo.model.ListaModel;
import toDo.toDo.service.ListaService;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "*")
public class ListaController {

    @Autowired
    private ListaService listaService;

    @PostMapping("/toDo")
    public ResponseEntity createItem(@Valid @RequestBody ListaRecordDto listaRecordDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(listaService.createItem(listaRecordDto));
    }

    @GetMapping("/toDo")
    public ResponseEntity<List<ListaModel>> getAllItems() {
        return ResponseEntity.status(HttpStatus.OK).body(listaService.findAll());
    }

    @GetMapping("/toDo/{id}")
    public ResponseEntity<Object> getItemById(@PathVariable (value="id") Integer id) {
        Optional<ListaModel>  optional= listaService.finfById(id);
        if(optional.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Item não encontrado");
        }
        return ResponseEntity.status(HttpStatus.OK).body(optional.get());
    }

    @PutMapping("/toDo/{id}")
    public ResponseEntity<Object> updtaeItem(@PathVariable(value="id") Integer id, @Valid @RequestBody ListaRecordDto listaRecordDto) {
        ListaModel newList=listaService.updateItem(id, listaRecordDto);
        if(newList==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Item não encontrado");
        }
        return ResponseEntity.status(HttpStatus.OK).body(newList);
    }

    @DeleteMapping("/toDo/{id}")
    public ResponseEntity<Object> deleteItem(@PathVariable(value="id") Integer id) {
        if(!listaService.deleteItem(id)){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Item não encontrado");
        }
        return ResponseEntity.status(HttpStatus.OK).body("Item deletado com sucesso");
    }
}
