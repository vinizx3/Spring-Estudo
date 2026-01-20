package com.github.vinizx3.arquiteturaspring.automaker.Entities;

public class Key {
    private Automaker automaker;
    private String type;
    private CarModel model;

    public Automaker getAutomaker() {
        return automaker;
    }
    public String getType(){
        return type;
    }
    public CarModel getModel(){
        return model;
    }
    public void setAutomaker(Automaker automaker){
        this.automaker = automaker;
    }
    public void setType(String type){
        this.type = type;
    }
    public void setModel(CarModel model){
        this.model = model;
    }

}
