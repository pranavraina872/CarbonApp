package com.carbon.carbon.controller;

import com.carbon.carbon.entity.EnergyUsage;
import com.carbon.carbon.repository.EnergyUsageRepo;
import com.carbon.carbon.service.EnergyUsageService;
import com.carbon.carbon.service.MLcommunicateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController


public class EnergyUsageController {
    @Autowired private EnergyUsageService energyusageservice;

    @Autowired
    private EnergyUsageRepo repo;

    @Autowired
    MLcommunicateService mlCommunicateService;

    @PostMapping("/data")
    public void postData(@RequestBody EnergyUsage energyUsage) {

        EnergyUsage energyUsage1 = new EnergyUsage();

     double predictedCarbon=   mlCommunicateService.callUrl(energyUsage.getKwh(),energyUsage.getPetrolLitres(),energyUsage.getWastage());
        double carbonFootprints= energyusageservice.calculate(energyUsage.getKwh(),energyUsage.getPetrolLitres(),energyUsage.getWastage(),energyUsage.getCarbonFootprints());

        energyUsage1.setKwh(energyUsage.getKwh());
        energyUsage1.setPetrolLitres(energyUsage.getPetrolLitres());
        energyUsage1.setWastage(energyUsage.getWastage());
        energyUsage1.setCarbonFootprints(carbonFootprints);
        energyUsage1.setPredictedCarbon(predictedCarbon);

        repo.save(energyUsage1);



    }

}
