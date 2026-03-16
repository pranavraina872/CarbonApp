package com.carbon.carbon.controller;


import com.carbon.carbon.service.MLcommunicateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MLController {

    @Autowired
    MLcommunicateService mlCommunicateService;

    @GetMapping("/carbon")
    public void getCarbon(@RequestParam double electricity, @RequestParam double petrol, @RequestParam double wastage) {
        mlCommunicateService.callUrl(electricity,petrol,wastage);
    }
}
