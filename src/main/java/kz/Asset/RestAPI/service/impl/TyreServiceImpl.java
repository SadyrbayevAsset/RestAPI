package kz.Asset.RestAPI.service.impl;

import kz.Asset.RestAPI.dto.AddTyreDto;
import kz.Asset.RestAPI.dto.GetTyreDto;
import kz.Asset.RestAPI.dto.UpdateTyreDto;
import kz.Asset.RestAPI.entity.Tyre;
import kz.Asset.RestAPI.mapper.TyreMapper;
import kz.Asset.RestAPI.repository.TyreRepository;
import kz.Asset.RestAPI.service.TyreService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TyreServiceImpl implements TyreService {
    private final TyreRepository tyreRepository;
    private final TyreMapper tyreMapper;
    public List<GetTyreDto> getAllTyres(){
        return tyreMapper.tyreToGetTyreDtoList(tyreRepository.findAll());
    }
    public GetTyreDto getTyre(Long id){
        return tyreMapper.tyreToGetTyreDto(tyreRepository.findById(id).get());
    }
    public AddTyreDto addTyre(AddTyreDto addTyreDto){
        return tyreMapper.tyreToAddTyreDto(tyreRepository.save(tyreMapper.addTyreDtoToTyre(addTyreDto)));
    }
    public void deleteTyre(Long id){
        tyreRepository.deleteById(id);
    }
    public UpdateTyreDto updateTyre(Long id, UpdateTyreDto updateTyreDto){
        Tyre toUpdate = tyreRepository.findById(id).get();
        toUpdate.setName(updateTyreDto.getTyreName());
        toUpdate.setManufacturer(updateTyreDto.getManufacturer());
        toUpdate.setPrice(updateTyreDto.getPrice());
        toUpdate.setProfile(updateTyreDto.getTyreProfile());
        return tyreMapper.tyreToUpdateTyreDto(tyreRepository.save(toUpdate));
    }
}
