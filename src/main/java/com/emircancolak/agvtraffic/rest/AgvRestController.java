package com.emircancolak.agvtraffic.rest;

import com.emircancolak.agvtraffic.model.Agv;
import com.emircancolak.agvtraffic.service.AgvService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/agvs")
public class AgvRestController {
    private final AgvService agvService;

    public AgvRestController(AgvService agvService){
        this.agvService = agvService;
    }
    @GetMapping
    public List<Agv> getAllAgvs() {
        return agvService.getAllAgvs();
    }

    @PostMapping("/step")
    public List<Agv> advanceOneSecond(){
        agvService.advanceOneSecond();
        return agvService.getAllAgvs();
    }
}
