package com.shiptrack.backend.dto;

import lombok.Data;

@Data
public class ShipmentRequest {

    private String origin;

    private String destination;

    private Double weight;
}