package com.github.vinizx3.arquiteturaspring.automaker.api;

import com.github.vinizx3.arquiteturaspring.automaker.Entities.Bmw335;
import com.github.vinizx3.arquiteturaspring.automaker.Entities.*;
import com.github.vinizx3.arquiteturaspring.automaker.Status.CarStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cars")
public class ManufacturingControl {

    @Autowired
    @N20
    private Engine engineN20;

    @Autowired
    @N55
    private Engine engineN55;

    @Autowired
    @R18
    private Engine engineR18;

    @PostMapping
    public CarStatus startEngine(@RequestBody Key key){
        Car car;
        if (key.getAutomaker() == Automaker.BMW && key.getModel() == CarModel.BMW_320){
            car = new Bmw320(engineN20);
            return car.ignition(key);
        }
        if (key.getAutomaker() == Automaker.HONDA && key.getModel() == CarModel.HONDA_CIVIC){
            car = new HondaCivic(engineR18);
            return car.ignition(key);
        }
        if (key.getAutomaker() == Automaker.BMW && key.getModel() == CarModel.BMW_335){
            car = new Bmw335(engineN55);
            return car.ignition(key);
        }
        return new CarStatus("Invalid key for this car.");
    }
}
