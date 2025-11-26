package kz.Asset.RestAPI.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateTyreDto {
    private String tyreName;
    private String tyreProfile;
    private int price;
    private String manufacturer;
}
