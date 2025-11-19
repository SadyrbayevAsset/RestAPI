package kz.Asset.RestAPI.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Table(name = "tyres")
@Entity
@Getter
@Setter
public class Tyre{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "profile")
    private String profile;

    @Column(name = "price")
    private int price;

    @Column(name = "manufacturer")
    private String manufacturer;
}
