package com.github.vinizx3.arquiteturaspring.automaker.Entities;

import java.awt.*;

public class Bmw320 extends Car {
    public Bmw320(Engine engine){
        super(engine);
        setModel("320i");
        setAutomaker(Automaker.BMW);
        setColor(Color.white);
        setEngine(engine);
    }
}
