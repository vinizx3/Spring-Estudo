package com.github.vinizx3.arquiteturaspring.automaker.Entities;

import java.awt.*;

public class Bmw335 extends Car {
    public Bmw335(Engine engine){
        super(engine);
        setModel("335i");
        setAutomaker(Automaker.BMW);
        setColor(Color.white);
        setEngine(engine);
    }
}
