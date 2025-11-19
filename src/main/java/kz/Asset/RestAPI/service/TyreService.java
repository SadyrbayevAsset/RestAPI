package kz.Asset.RestAPI.service;

import kz.Asset.RestAPI.entity.Tyre;
import org.springframework.stereotype.Service;

import java.util.List;

public interface TyreService {
    public List<Tyre> getAllTyres();
    public Tyre getTyre(Long id);
    public Tyre addTyre(Tyre tyre);
    public void deleteTyre(Long id);
    public Tyre updateTyre(Long id,Tyre tyre);

}
