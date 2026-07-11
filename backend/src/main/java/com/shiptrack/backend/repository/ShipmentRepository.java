package com.shiptrack.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shiptrack.backend.entity.Shipment;

public interface ShipmentRepository
        extends JpaRepository<Shipment,Long>{

}