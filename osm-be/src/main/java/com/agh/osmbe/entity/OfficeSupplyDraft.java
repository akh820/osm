package com.agh.osmbe.entity;

import com.agh.osmbe.enums.supply.SupplyDraftStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "office_supply_draft")
public class OfficeSupplyDraft extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    private OfficeSupply officeSupply;

    @ManyToOne(fetch = FetchType.LAZY)
    private OfficeSupplyRequest officeSupplyRequest;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    @Column(nullable = false)
    private Integer quantity;

    @Enumerated(EnumType.STRING)
    @Column(length = 50, nullable = false)
    private SupplyDraftStatus status = SupplyDraftStatus.PENDING;
}
