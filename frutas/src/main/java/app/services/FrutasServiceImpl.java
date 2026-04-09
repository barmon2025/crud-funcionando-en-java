package app.services;

import app.models.Fruta;
import app.models.FrutaRepitoryDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FrutasServiceImpl implements IFrutaService{

    @Autowired
    FrutaRepitoryDao frutaRepitoryDao;//AQUI SE INYECTA EL REPOSITORIO
    @Override
    public List<Fruta> findAll() {
        return (List<Fruta>)frutaRepitoryDao.findAll();
    }

    @Override
    public Fruta findById(Long id) {
        return frutaRepitoryDao.findById(id).orElse(null);
    }

    @Override
    public Fruta save(Fruta fruta) {
        return frutaRepitoryDao.save(fruta);
    }

    @Override
    public Fruta update(Fruta fruta) {
        return frutaRepitoryDao.save(fruta);
    }

    @Override
    public Fruta deleteById(Long id) {
        Fruta fruta = frutaRepitoryDao.findById(id).orElse(null);
        frutaRepitoryDao.deleteById(id);
        return fruta;
    }
}
