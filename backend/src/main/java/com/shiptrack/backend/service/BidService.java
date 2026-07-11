package com.shiptrack.backend.service;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.shiptrack.backend.dto.BidRequest;
import com.shiptrack.backend.entity.Bid;
import com.shiptrack.backend.entity.Role;
import com.shiptrack.backend.entity.Shipment;
import com.shiptrack.backend.entity.ShipmentStatus;
import com.shiptrack.backend.entity.User;
import com.shiptrack.backend.repository.BidRepository;
import com.shiptrack.backend.repository.ShipmentRepository;
import com.shiptrack.backend.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BidService {

    private final BidRepository bidRepository;
    private final ShipmentRepository shipmentRepository;
    private final UserRepository userRepository;
    
    public List<Bid> getBidsForShipment(Long shipmentId) {

        return bidRepository.findByShipmentId(shipmentId);
    }

    public Bid placeBid(
            BidRequest request,
            Authentication authentication){

        String email =
                authentication.getName();

        User carrier =
                userRepository.findByEmail(email)
                .orElseThrow(
                () -> new RuntimeException(
                        "User not found"));
        if(carrier.getRole() != Role.CARRIER){

            throw new RuntimeException(
                    "Only carriers can place bids");
        }

        Shipment shipment =
                shipmentRepository
                .findById(
                        request.getShipmentId())
                .orElseThrow(
                () -> new RuntimeException(
                        "Shipment not found"));

        Bid bid = Bid.builder()
                .amount(request.getAmount())
                .carrier(carrier)
                .shipment(shipment)
                .build();

        return bidRepository.save(bid);
    }

    public Shipment acceptBid(Long bidId){

        Bid bid =
                bidRepository.findById(bidId)
                .orElseThrow(
                () -> new RuntimeException(
                        "Bid not found"));

        Shipment shipment =
                bid.getShipment();

        shipment.setAssignedCarrier(
                bid.getCarrier());

        shipment.setStatus(
                ShipmentStatus.AWAITING_PICKUP);

        return shipmentRepository.save(
                shipment);
    }

}