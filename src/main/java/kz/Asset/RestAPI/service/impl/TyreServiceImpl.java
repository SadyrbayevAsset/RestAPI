package kz.Asset.RestAPI.service.impl;

import kz.Asset.RestAPI.entity.Tyre;
import kz.Asset.RestAPI.repository.TyreRepository;
import kz.Asset.RestAPI.service.TyreService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TyreServiceImpl implements TyreService {
    private final TyreRepository tyreRepository;
    public List<Tyre> getAllTyres(){
        return tyreRepository.findAll();
    }
    public Tyre getTyre(Long id){
        return tyreRepository.findById(id).get();
    }
    public Tyre addTyre(Tyre tyre){
        return tyreRepository.save(tyre);
    }
    public void deleteTyre(Long id){
        tyreRepository.deleteById(id);
    }
    public Tyre updateTyre(Long id,Tyre tyre){
        Tyre toUpdate = tyreRepository.findById(id).get();
        toUpdate.setName(tyre.getName());
        toUpdate.setManufacturer(tyre.getManufacturer());
        toUpdate.setPrice(tyre.getPrice());
        toUpdate.setPrice(tyre.getPrice());
        return tyreRepository.save(toUpdate);
    }
}
