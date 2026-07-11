package com.shiptrack.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shiptrack.backend.entity.Bid;

public interface BidRepository
        extends JpaRepository<Bid,Long>{

    List<Bid> findByShipmentId(Long shipmentId);

}