package toDo.toDo.service;

import jakarta.transaction.Transactional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import toDo.toDo.dto.ListaRecordDto;
import toDo.toDo.model.ListaModel;
import toDo.toDo.repository.ListaRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ListaService {

    @Autowired
    private ListaRepository listaRepository;

    //create
    @Transactional
    public ListaModel createItem(ListaRecordDto listaRecordDto) {
        var newItem= new ListaModel();
        BeanUtils.copyProperties(listaRecordDto, newItem);//de dto p/ model
        //BEAN-oferecer métodos para acessar e manipular propriedades de objetos dinamicamente
        return listaRepository.save(newItem);
    }

    //read
    @Transactional
    public List<ListaModel> findAll(){return listaRepository.findAll();}
    //read by id
    @Transactional
    public Optional<ListaModel> finfById(Integer id){return listaRepository.findById(id);}

    //update
    @Transactional
    public ListaModel updateItem(Integer id, ListaRecordDto listaRecordDto) {
        Optional<ListaModel> optional=listaRepository.findById(id);
        if(optional.isEmpty()) return null;
        var listaModel= optional.get();
        BeanUtils.copyProperties(listaRecordDto,listaModel);
        return listaRepository.save(listaModel);
    }
    //delete
    @Transactional
    public boolean deleteItem(Integer id) {
        if(!listaRepository.existsById(id))return false;
        listaRepository.deleteById(id);
        return true;
    }


}
