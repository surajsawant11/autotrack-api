
package com.autotrack_api.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "t_vehicle")
public class VehicleModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String vehicleName;

    @Column(nullable = false, unique = true)
    private String registrationNumber;

    private String vehicleType;

    private String brand;

    private String model;

    private Integer manufacturingYear;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserModel user;

    @Column(name = "user_id", insertable = false, updatable = false)
    private Long userId;

    
}
