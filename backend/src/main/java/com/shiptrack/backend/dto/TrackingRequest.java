package com.shiptrack.backend.dto;

import lombok.Data;

@Data
public class TrackingRequest {

    private Long shipmentId;

    private Double latitude;

    private Double longitude;
}