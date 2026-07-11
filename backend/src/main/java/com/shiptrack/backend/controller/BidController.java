package com.shiptrack.backend.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.shiptrack.backend.dto.BidRequest;
import com.shiptrack.backend.entity.Bid;
import com.shiptrack.backend.entity.Shipment;
import com.shiptrack.backend.service.BidService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/bids")
@RequiredArgsConstructor
public class BidController {

    private final BidService bidService;
    
    @GetMapping("/shipment/{shipmentId}")
    public List<Bid> getBidsForShipment(
            @PathVariable Long shipmentId) {

        return bidService.getBidsForShipment(shipmentId);
    }

    @PostMapping
    @PreAuthorize("hasRole('CARRIER')")
    public Bid placeBid(
            @RequestBody BidRequest request,
            Authentication authentication){

        return bidService.placeBid(
                request,
                authentication);
    }

    @PutMapping("/accept/{bidId}")
    @PreAuthorize("hasRole('SHIPPER')")
    public Shipment acceptBid(
            @PathVariable Long bidId){

        return bidService.acceptBid(
                bidId);
    }

}