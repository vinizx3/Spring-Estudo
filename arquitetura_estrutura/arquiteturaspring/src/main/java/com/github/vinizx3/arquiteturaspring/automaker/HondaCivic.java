package com.github.vinizx3.arquiteturaspring.automaker;

import java.awt.*;

public class HondaCivic extends Car {
    public HondaCivic(Engine engine){
        super(engine);
        setModel("Civic");
        setAutomaker(Automaker.Honda);
        setColor(Color.gray);
        setEngine(engine);
    }
}
