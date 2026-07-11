package com.shiptrack.backend.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.shiptrack.backend.dto.TrackingRequest;
import com.shiptrack.backend.entity.Shipment;
import com.shiptrack.backend.entity.Tracking;
import com.shiptrack.backend.repository.ShipmentRepository;
import com.shiptrack.backend.repository.TrackingRepository;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class TrackingService {

    private final TrackingRepository trackingRepository;
    private final ShipmentRepository shipmentRepository;

    public Tracking updateLocation(
            TrackingRequest request) {

        Shipment shipment =
                shipmentRepository.findById(
                        request.getShipmentId())
                .orElseThrow(
                        () -> new RuntimeException(
                                "Shipment not found"));

        Tracking tracking = Tracking.builder()
                .shipment(shipment)
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .timestamp(LocalDateTime.now())
                .build();

        return trackingRepository.save(tracking);
    }

    public List<Tracking> getTrackingHistory(
            Long shipmentId) {

        return trackingRepository
                .findByShipmentId(shipmentId);
    }
}
