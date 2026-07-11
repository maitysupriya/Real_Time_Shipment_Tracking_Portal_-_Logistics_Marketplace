package com.shiptrack.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shiptrack.backend.entity.Tracking;

public interface TrackingRepository
        extends JpaRepository<Tracking, Long> {

    List<Tracking> findByShipmentId(Long shipmentId);
}