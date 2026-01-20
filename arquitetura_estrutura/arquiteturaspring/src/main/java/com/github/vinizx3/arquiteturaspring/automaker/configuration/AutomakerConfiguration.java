package com.github.vinizx3.arquiteturaspring.automaker.configuration;

import com.github.vinizx3.arquiteturaspring.automaker.Entities.Engine;
import com.github.vinizx3.arquiteturaspring.automaker.Entities.EngineType;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AutomakerConfiguration {

    @Bean(name = "engineN20")
    public Engine engineN20(){
        var engine = new Engine();
        engine.setHp(185);
        engine.setCilinders(4);
        engine.setModel("N20");
        engine.setLiterage(2.0);
        engine.setType(EngineType.Turbo);
        return engine;
    }

    @Bean(name = "engineR18")
    public Engine engineR18(){
        var engine = new Engine();
        engine.setHp(140);
        engine.setCilinders(4);
        engine.setModel("R18");
        engine.setLiterage(1.8);
        engine.setType(EngineType.Aspirated);
        return engine;
    }

    @Bean(name = "engineN55")
    public Engine engineN55(){
        var engine = new Engine();
        engine.setHp(306);
        engine.setCilinders(6);
        engine.setModel("N55");
        engine.setLiterage(3.0);
        engine.setType(EngineType.Turbo);
        return engine;
    }
}
