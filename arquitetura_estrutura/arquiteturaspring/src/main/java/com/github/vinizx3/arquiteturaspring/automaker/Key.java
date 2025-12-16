package com.github.vinizx3.arquiteturaspring.automaker;

public class Key {
    private Automaker automaker;
    private String type;

    public Automaker getAutomaker() {
        return automaker;
    }
    public String getTypo(){
        return type;
    }
    public void setAutomaker(Automaker automaker){
        this.automaker = automaker;
    }
    public void setType(String type){
        this.type = type;
    }
}
