package com.barmon.microservice.service;

import com.barmon.microservice.models.entity.Producto;

import java.util.List;

public interface IProutoService {
  public List<Producto> findAll();
  public Producto findById(Long id);

}

