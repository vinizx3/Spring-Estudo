package com.github.vinizx3.arquiteturaspring.automaker.Entities;

import java.awt.*;

public class HondaCivic extends Car {
    public HondaCivic(Engine engine){
        super(engine);
        setModel("Civic");
        setAutomaker(Automaker.HONDA);
        setColor(Color.gray);
        setEngine(engine);
    }
}
