package kz.Asset.RestAPI.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GetTyreDto {
    private Long id;
    private String tyreName;
    private String tyreProfile;
    private int price;
}
