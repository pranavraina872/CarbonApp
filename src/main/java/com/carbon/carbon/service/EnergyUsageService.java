package com.carbon.carbon.service;

import org.springframework.stereotype.Service;

@Service
public class EnergyUsageService {

    public double calculate(double kwh ,double petrol ,double wastage, double carbon) {
     double ele=kwh*.92;
     double petm=petrol*.52;
     double wast=wastage*.10;
       return carbon =ele+petm+wast;


    }
}
