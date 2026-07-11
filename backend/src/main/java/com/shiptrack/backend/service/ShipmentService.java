package com.shiptrack.backend.service;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.shiptrack.backend.entity.Role;
import com.shiptrack.backend.entity.Shipment;
import com.shiptrack.backend.entity.ShipmentStatus;
import com.shiptrack.backend.entity.User;
import com.shiptrack.backend.repository.ShipmentRepository;
import com.shiptrack.backend.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ShipmentService {

    private final ShipmentRepository shipmentRepository;
    private final UserRepository userRepository;

    // Create shipment
    public Shipment createShipment(
            Shipment shipment,
            Authentication authentication) {

        String email = authentication.getName();

        User shipper =
                userRepository.findByEmail(email)
                .orElseThrow(
                    () -> new RuntimeException(
                            "User not found")
                );
        if(shipper.getRole() != Role.SHIPPER){

            throw new RuntimeException(
                    "Only shippers can create shipments");
        }

        shipment.setShipper(shipper);

        shipment.setStatus(
                ShipmentStatus.OPEN);

        return shipmentRepository.save(
                shipment);
    }

    // Get all shipments
    public List<Shipment> getAllShipments(){

        return shipmentRepository.findAll();
    }

    // Get shipment by id
    public Shipment getShipmentById(
            Long shipmentId){

        return shipmentRepository.findById(
                shipmentId)
                .orElseThrow(
                () -> new RuntimeException(
                        "Shipment not found"));
    }

    // Start shipment transit
    public Shipment startTransit(
            Long shipmentId){

        Shipment shipment =
                shipmentRepository.findById(
                        shipmentId)
                .orElseThrow(
                () -> new RuntimeException(
                        "Shipment not found"));

        shipment.setStatus(
                ShipmentStatus.IN_TRANSIT);

        return shipmentRepository.save(
                shipment);
    }

    // Complete delivery
    public Shipment completeDelivery(
            Long shipmentId){

        Shipment shipment =
                shipmentRepository.findById(
                        shipmentId)
                .orElseThrow(
                () -> new RuntimeException(
                        "Shipment not found"));

        shipment.setStatus(
                ShipmentStatus.DELIVERED);

        return shipmentRepository.save(
                shipment);
    }

}