package com.agh.osmbe.entity;


import com.agh.osmbe.enums.supply.SupplyRequestStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "office_supply_request")
public class OfficeSupplyRequest extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    @Column(length = 50, nullable = false)
    private SupplyRequestStatus status = SupplyRequestStatus.IN_REVIEW;

    @Column(columnDefinition = "TEXT")
    private String rejectionReason;

    @Column(length = 50, nullable = false)
    private String approver;
}
