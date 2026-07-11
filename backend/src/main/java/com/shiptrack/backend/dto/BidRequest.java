package com.shiptrack.backend.dto;

import lombok.Data;

@Data
public class BidRequest {

    private Double amount;

    private Long shipmentId;
}