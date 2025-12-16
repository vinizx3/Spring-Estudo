package com.github.vinizx3.arquiteturaspring.automaker;

import java.awt.*;

public class Car {
    private String model;
    private Color color;
    private Engine engine;
    private Automaker automaker;

    public Car (Engine engine){
        this.engine = engine;
    }

    public String getModel(){
        return model;
    }
    public Color getColor(){
        return color;
    }
    public Engine getEngine(){
        return engine;
    }
    public Automaker getAutomaker(){
        return automaker;
    }
    public void setModel(String model){
        this.model = model;
    }
    public void setColor(Color color){
        this.color = color;
    }
    public void setEngine(Engine engine){
        this.engine = engine;
    }
    public void setAutomaker(Automaker automaker){
        this.automaker = automaker;
    }

    public CarStatus ignition(Key key){
        if (key.getAutomaker() != this.automaker){
            return new CarStatus("It is not possible to start the car with this key.");
        } return new CarStatus("car started with engine: " + engine.toString());
    }
}
