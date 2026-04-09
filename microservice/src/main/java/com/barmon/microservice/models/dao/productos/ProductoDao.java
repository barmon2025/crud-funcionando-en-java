package com.barmon.microservice.models.dao.productos;

import com.barmon.microservice.models.entity.Producto;
import org.springframework.data.repository.CrudRepository;

public interface ProductoDao extends CrudRepository<Producto, Long> {
}
