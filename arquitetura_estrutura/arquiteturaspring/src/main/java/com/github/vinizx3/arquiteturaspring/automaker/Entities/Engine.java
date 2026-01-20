package com.github.vinizx3.arquiteturaspring.automaker.Entities;

public class Engine {
    private String model;
    private Integer hp;
    private Integer cilinders;
    private Double literage;
    private EngineType type;

    public String getModel(){
        return model;
    }
    public Integer getHp(){
        return hp;
    }
    public Integer getCilinders(){
        return cilinders;
    }
    public Double getLiterage(){
        return literage;
    }
    public EngineType getType(){
        return type;
    }
    public void setModel(String model){
        this.model = model;
    }
    public void setHp(Integer hp){
        this.hp = hp;
    }
    public void setCilinders(Integer cilinders){
        this.cilinders = cilinders;
    }
    public void setLiterage(Double literage){
        this.literage = literage;
    }
    public void setType(EngineType type){
        this.type = type;
    }

    @Override
    public String toString() {
        return "Engine{" +
                "model='" + model + '\'' +
                ", hp=" + hp +
                ", cilinders=" + cilinders +
                ", literage=" + literage +
                ", type=" + type +
                '}';
    }
}
