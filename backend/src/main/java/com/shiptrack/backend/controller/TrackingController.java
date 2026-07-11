package com.shiptrack.backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.shiptrack.backend.dto.TrackingRequest;
import com.shiptrack.backend.entity.Tracking;
import com.shiptrack.backend.service.TrackingService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/tracking")
@RequiredArgsConstructor
public class TrackingController {

    private final TrackingService trackingService;

    @PostMapping("/update")
    public Tracking updateLocation(
            @RequestBody TrackingRequest request) {

        return trackingService.updateLocation(
                request);
    }

    @GetMapping("/{shipmentId}")
    public List<Tracking> getTrackingHistory(
            @PathVariable Long shipmentId) {

        return trackingService
                .getTrackingHistory(shipmentId);
    }
}
