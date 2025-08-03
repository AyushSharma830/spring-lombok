package com.example.spring_6_lombok.model;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
public class Beer {
    private UUID uuid;
    private String name;
}
