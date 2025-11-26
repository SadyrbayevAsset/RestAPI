package kz.Asset.RestAPI.service;

import kz.Asset.RestAPI.dto.AddTyreDto;
import kz.Asset.RestAPI.dto.GetTyreDto;
import kz.Asset.RestAPI.dto.UpdateTyreDto;
import kz.Asset.RestAPI.entity.Tyre;

import java.util.List;

public interface TyreService {
    public List<GetTyreDto> getAllTyres();
    public GetTyreDto getTyre(Long id);
    public AddTyreDto addTyre(AddTyreDto addTyreDto);
    public void deleteTyre(Long id);
    public UpdateTyreDto updateTyre(Long id, UpdateTyreDto updateTyreDto);

}
