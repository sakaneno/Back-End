package com.example.conect.Controlar;

import com.example.conect.Infraextruture.Modelos.cepModelos;
import com.example.conect.Servico.Servico;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cep")
public class Controlar {
    @Autowired
    private Servico serv;

    @PostMapping
    public ResponseEntity<cepModelos> salvarCep(@RequestBody cepModelos cep){
        return ResponseEntity.ok(serv.save(cep));
    }

    @GetMapping
    public List<cepModelos> listarTodos(){
        return serv.ListarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<cepModelos> buscarId(@PathVariable int id){
           return serv.busId(id)
                   .map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable int id){
        serv.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
