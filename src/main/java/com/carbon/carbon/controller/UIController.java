package com.carbon.carbon.controller;

import com.carbon.carbon.dto.SuggestedValues;
import com.carbon.carbon.entity.EnergyUsage;
import com.carbon.carbon.repository.EnergyUsageRepo;
import com.carbon.carbon.service.EnergyUsageService;
import com.carbon.carbon.service.MLcommunicateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller

public class UIController {
    @Autowired private EnergyUsageService energyusageservice;

    @Autowired
    private EnergyUsageRepo repo;

    @Autowired
    MLcommunicateService mlCommunicateService;

    @PostMapping("/data/test")
    public String postData1(@ModelAttribute EnergyUsage energyUsage,Model model) {

        EnergyUsage energyUsage1 = new EnergyUsage();

        SuggestedValues suggestedValues = mlCommunicateService.callUrl(energyUsage.getKwh(), energyUsage.getPetrolLitres(), energyUsage.getWastage());
        double carbonFootprints = energyusageservice.calculate(energyUsage.getKwh(), energyUsage.getPetrolLitres(), energyUsage.getWastage(), energyUsage.getCarbonFootprints());

        energyUsage1.setKwh(energyUsage.getKwh());
        energyUsage1.setPetrolLitres(energyUsage.getPetrolLitres());
        energyUsage1.setWastage(energyUsage.getWastage());
        energyUsage1.setCarbonFootprints(carbonFootprints);
        energyUsage1.setPredictedCarbon(suggestedValues.getPredictedCarbon());
        energyUsage1.setSuggestedElectricity(suggestedValues.getSuggestedElectricity());
        energyUsage1.setSuggestedPetrol(suggestedValues.getSuggestedPetrol());

        repo.save(energyUsage1);
        model.addAttribute("energyUsage", energyUsage1);
        return "calculate";

    }
    @GetMapping("/")
    public  String view(Model model){
        model.addAttribute("energy",new EnergyUsage());
        return"home";


    }

}
