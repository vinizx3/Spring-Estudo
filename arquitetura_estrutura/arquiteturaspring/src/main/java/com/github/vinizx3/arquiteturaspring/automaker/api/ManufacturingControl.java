package com.github.vinizx3.arquiteturaspring.automaker.api;

import com.github.vinizx3.arquiteturaspring.automaker.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cars")
public class ManufacturingControl {

    @Autowired
    @Qualifier("engineBmw")
    private Engine engine1;

    @Autowired
    @Qualifier("engineHonda")
    private Engine engine2;

    @PostMapping
    public CarStatus startEngine(@RequestBody Key key){
        if (key.getAutomaker() == Automaker.Bmw){
            var car = new Bmw320(engine1);
            return car.ignition(key);
        }
        if (key.getAutomaker() == Automaker.Honda){
            var car2 = new HondaCivic(engine2);
            return car2.ignition(key);
        }
        return new CarStatus("");
    }
}
