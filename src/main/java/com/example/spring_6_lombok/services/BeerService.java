package com.example.spring_6_lombok.services;

import com.example.spring_6_lombok.model.Beer;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class BeerService {
    public Beer getBeer(){
        Beer beer = new Beer();
        beer.setName("ay");
        beer.setUuid(UUID.randomUUID());
        return beer;
    }
}
