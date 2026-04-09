package appclientes.controllers;

import appclientes.services.IClienteService;
import appclientes.models.entity.Cliente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@RestController
public class ClienteController {

    @Autowired
    IClienteService clienteService;

    @GetMapping("/clientes")
    public List<Cliente>  Clientes (){
        return clienteService.findAll();
    }

    @GetMapping("/clientes/{id}")
    public Cliente cliente(@PathVariable Long id){
        return clienteService.findById(id);
    }

    @PostMapping("/clientes")
    public Cliente saveCliente(@RequestBody Cliente cliente){
        return clienteService.save(cliente);
    }

    @PutMapping("/clientes")
    public Cliente updateCliente(@RequestBody Cliente cliente){
        return clienteService.save(cliente);
    }

    @DeleteMapping("/clientes/{id}")
    public String deleteCliente(@RequestBody Long id){
        return clienteService.deleteById(id);
    }
}
