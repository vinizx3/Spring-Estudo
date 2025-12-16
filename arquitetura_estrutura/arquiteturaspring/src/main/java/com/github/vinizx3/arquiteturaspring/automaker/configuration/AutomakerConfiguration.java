package com.github.vinizx3.arquiteturaspring.automaker.configuration;

import com.github.vinizx3.arquiteturaspring.automaker.Engine;
import com.github.vinizx3.arquiteturaspring.automaker.EngineType;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AutomakerConfiguration {

    @Bean(name = "engineBmw")
    public Engine engineTurbo(){
        var engine = new Engine();
        engine.setHp(185);
        engine.setCilinders(4);
        engine.setModel("N20");
        engine.setLiterage(2.0);
        engine.setType(EngineType.Turbo);
        return engine;
    }

    @Bean(name = "engineHonda")
    public Engine engineAspirated(){
        var engine = new Engine();
        engine.setHp(140);
        engine.setCilinders(4);
        engine.setModel("R18");
        engine.setLiterage(1.8);
        engine.setType(EngineType.Aspirated);
        return engine;
    }
}
