package com.ejemplosuma.demo.controller;


import com.ejemplosuma.demo.model.Operacion;
import com.ejemplosuma.demo.repository.OperacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class OperacionController {

    @Autowired
    private OperacionRepository repository;

    @PostMapping("/suma")
    public Operacion sumar(@RequestBody Operacion operacion) {

        int resultado = operacion.getNum1() + operacion.getNum2();

        operacion.setResultado(resultado);

        return repository.save(operacion);
    }

    @GetMapping("/sumas")
    public List<Operacion> listar() {
        return repository.findAll();
    }

    @GetMapping("/sumas/{id}")
    public Operacion obtenerPorId(@PathVariable Long id) {
    return repository.findById(id).orElse(null);
    }
}