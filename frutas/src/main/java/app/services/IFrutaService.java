package app.services;

import app.models.Fruta;

import java.util.List;

public interface IFrutaService {
    public List<Fruta> findAll();
    public Fruta findById(Long id);
    public Fruta save(Fruta fruta);
    public Fruta update(Fruta fruta);
    public Fruta deleteById(Long id);
}