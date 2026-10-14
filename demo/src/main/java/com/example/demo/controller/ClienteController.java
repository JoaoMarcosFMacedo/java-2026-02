package com.example.demo.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/api/v1/cliente");

public class ClienteController{

    @PostMapping("/novoCliente")
    public ClienteModel novoCliente(@RequestBody ClienteModel clienteModel){
        return cliente;
    }
    
    @GetMapping("/hello")
    public String hello(){
        return "Hello, World!";
    }

    @GetMApping("cliente/{id}")
    public ClienteModel findById(@PathVariable long id){
        return new ClienteModel(id, "Cliente " + id);
    }
}

