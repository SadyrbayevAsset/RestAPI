package kz.Asset.RestAPI.dto;

import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddTyreDto {
    private String tyreName;
    private String tyreProfile;
    private int price;
    private String manufacturer;
}
