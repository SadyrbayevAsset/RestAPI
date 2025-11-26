package kz.Asset.RestAPI.mapper;

import kz.Asset.RestAPI.dto.AddTyreDto;
import kz.Asset.RestAPI.dto.GetTyreDto;
import kz.Asset.RestAPI.dto.UpdateTyreDto;
import kz.Asset.RestAPI.entity.Tyre;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TyreMapper {
    @Mapping(source = "name", target = "tyreName")
    @Mapping(source = "profile", target = "tyreProfile")
    GetTyreDto tyreToGetTyreDto(Tyre tyre);
    @Mapping(source = "tyreName", target = "name")
    @Mapping(source = "tyreProfile", target = "profile")
    Tyre getTyreDtoToTyre(GetTyreDto getTyreDto);
    @Mapping(source = "name", target = "tyreName")
    @Mapping(source = "profile", target = "tyreProfile")
    List<GetTyreDto> tyreToGetTyreDtoList(List<Tyre> tyres);
    @Mapping(source = "name",target = "tyreName")
    @Mapping(source = "profile",target = "tyreProfile")
    AddTyreDto tyreToAddTyreDto(Tyre tyre);
    @Mapping(source = "tyreName",target = "name")
    @Mapping(source = "tyreProfile",target = "profile")
    Tyre addTyreDtoToTyre(AddTyreDto addTyreDto);
    @Mapping(source = "name",target = "tyreName")
    @Mapping(source = "profile",target = "tyreProfile")
    UpdateTyreDto tyreToUpdateTyreDto(Tyre tyre);
    @Mapping(source = "tyreName",target = "name")
    @Mapping(source = "tyreProfile",target = "profile")
    Tyre updateTyreDtoToTyre(UpdateTyreDto updateTyreDto);
}

