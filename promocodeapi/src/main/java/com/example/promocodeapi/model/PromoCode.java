package com.example.promocodeapi.model;

import lombok.Data;
import java.time.Instant;

@Data
public class PromoCode {
    private String id;
    private String code;
    private String description;
    private String discountType; // percentage / fixed
    private Double discountValue;
    private Integer maxUses;
    private Integer usedCount;
    private Integer userLimit;
    private Double minPurchaseAmount;
    private Instant startDate;
    private Instant endDate;
    private boolean active;
    private Integer createdBy;
    private Instant createdAt;
    private Instant updatedAt;
    private Integer appliesToCourseId; // nullable
    private boolean firstTimeOnly;
    private String platform; // web / mobile / both
    private boolean autoApply;
}
