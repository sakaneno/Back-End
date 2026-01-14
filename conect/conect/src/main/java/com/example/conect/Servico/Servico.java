package com.example.conect.Servico;

import com.example.conect.Infraextruture.Modelos.cepModelos;
import com.example.conect.Infraextruture.Repository.Repos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class Servico {

    @Autowired
    private Repos rep;

    public cepModelos save(cepModelos cepM){
    return rep.save(cepM);
    }

    public List<cepModelos> ListarTodos(){
        return rep.findAll();
    }

    public Optional<cepModelos> busId(int id){
        return rep.findById(id);
    }

    public void deletar(int id){
        rep.deleteById(id);
    }
}
