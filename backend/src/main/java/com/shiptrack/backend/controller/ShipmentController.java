package com.shiptrack.backend.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.shiptrack.backend.entity.Shipment;
import com.shiptrack.backend.service.ShipmentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/shipments")
@RequiredArgsConstructor
public class ShipmentController {

    private final ShipmentService shipmentService;

    // Create shipment
    @PostMapping
    @PreAuthorize("hasRole('SHIPPER')")
    public Shipment createShipment(
            @RequestBody Shipment shipment,
            Authentication authentication) {

        return shipmentService.createShipment(
                shipment,
                authentication);
    }

    // Get all shipments
    @GetMapping
    public List<Shipment> getAllShipments(){

        return shipmentService.getAllShipments();
    }

    // Get shipment by id
    @GetMapping("/{shipmentId}")
    public Shipment getShipmentById(
            @PathVariable Long shipmentId){

        return shipmentService.getShipmentById(
                shipmentId);
    }

    // Start transit
    @PutMapping("/start/{shipmentId}")
    public Shipment startTransit(
            @PathVariable Long shipmentId){

        return shipmentService.startTransit(
                shipmentId);
    }

    // Complete delivery
    @PutMapping("/deliver/{shipmentId}")
    public Shipment completeDelivery(
            @PathVariable Long shipmentId){

        return shipmentService.completeDelivery(
                shipmentId);
    }

}