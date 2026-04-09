package app.controllers;

import app.models.Fruta;
import app.services.IFrutaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class FrutaController {
    @Autowired
    IFrutaService frutaservice;

    @GetMapping("/frutas")
    public List<Fruta> frutas(){
        return frutaservice.findAll();
    };
    @GetMapping("/frutas/{id}")
    public Fruta fruta(@PathVariable Long id){
        return frutaservice.findById(id);
    };

    @PostMapping("/frutas")
    public Fruta createFruta(@RequestBody Fruta fruta){
        return frutaservice.save(fruta);
    }

    @PutMapping("/frutas")
    public Fruta updateFruta(@RequestBody Fruta fruta){
        return frutaservice.update(fruta);
    }
    @DeleteMapping("/frutas/{id}")
    public Fruta deleteFruta(@PathVariable Long id){
        return frutaservice.deleteById(id);
    };
}