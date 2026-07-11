package com.shiptrack.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="shipments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Shipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String origin;

    private String destination;

    private Double weight;

    @Enumerated(EnumType.STRING)
    private ShipmentStatus status;

    @ManyToOne
    @JoinColumn(name="shipper_id")
    private User shipper;

    @ManyToOne
    @JoinColumn(name="assigned_carrier_id")
    private User assignedCarrier;

}