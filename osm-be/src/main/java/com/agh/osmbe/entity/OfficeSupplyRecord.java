package com.agh.osmbe.entity;

import com.agh.osmbe.enums.Position;
import com.agh.osmbe.enums.supply.SupplyRecordType;
import jakarta.persistence.*;

@Entity
@Table(name = "office_supply_records")
public class OfficeSupplyRecord extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    private OfficeSupply officeSupply;

    @Column(length = 50, nullable = false)
    private String borrowerName; // 빌리사람이름 저장

    @Column(length = 50, nullable = false)
    @Enumerated(EnumType.STRING)
    private Position borrowerPosition = Position.STAFF;

    @Column(length = 50, nullable = false)
    private String approver; // 승인자 이름 저장

    @Column(length = 50, nullable = false)
    private SupplyRecordType status = SupplyRecordType.REGISTERED; // 순간의 데이터 상황

}
