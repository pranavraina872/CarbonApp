package com.carbon.carbon.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
@Entity
@Data
public class EnergyUsage {
    private double kwh;
    private double petrolLitres;
    private double wastage;
    private double carbonFootprints;
    private double predictedCarbon;
    private double suggestedElectricity;
    private double suggestedPetrol;
   @Id
   @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;


}
