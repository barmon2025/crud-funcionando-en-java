package appclientes.services;

import appclientes.models.entity.Cliente;
import java.util.List;

public interface IClienteService {
    public List<Cliente> findAll();
    public Cliente findById(Long id);
    public Cliente save(Cliente cliente);
    public String deleteById(Long id);
}