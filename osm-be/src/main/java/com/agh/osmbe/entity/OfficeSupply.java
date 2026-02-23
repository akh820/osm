package com.agh.osmbe.entity;

import com.agh.osmbe.enums.Position;
import com.agh.osmbe.enums.supply.SupplyCategory;
import com.agh.osmbe.enums.supply.SupplyStatus;
import com.agh.osmbe.enums.supply.SupplyUsageType;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "office_supplies")
public class OfficeSupply extends BaseEntity {

    @Column(length = 50, nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(length = 50, nullable = false)
    private SupplyCategory category = SupplyCategory.ETC;

    @Column(length = 50, nullable = false)
    private Integer quantity;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(length = 50, nullable = false)
    private Position allowedPosition = Position.STAFF;

    @Column(unique = true, updatable = false, nullable = false)
    private String assetNumber = UUID.randomUUID().toString().replaceAll("-", "");

    @Enumerated(EnumType.STRING)
    @Column(length = 50, nullable = false)
    private SupplyStatus status = SupplyStatus.AVAILABLE;

    @Enumerated(EnumType.STRING)
    @Column(length = 50, nullable = false)
    private SupplyUsageType usageType = SupplyUsageType.NON_CONSUMABLE;

    @Column(length = 500, nullable = false)
    private String image;

    @Column(nullable = false)
    private Boolean isDeleted = Boolean.FALSE;

}
