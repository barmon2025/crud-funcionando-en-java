package com.barmon.microservice.controllers;

import com.barmon.microservice.models.entity.Producto;
import com.barmon.microservice.service.IProutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductoController {
    @Autowired
    IProutoService proutoService;

    @GetMapping("/productos")
    public List<Producto> productos(){
        return proutoService.findAll();
    }

    @GetMapping("/productos/{id}")
    public Producto producto(@PathVariable Long id){
        return proutoService.findById(id);
    }

}

