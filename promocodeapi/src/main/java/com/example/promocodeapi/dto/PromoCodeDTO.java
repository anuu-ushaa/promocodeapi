package com.example.promocodeapi.dto;

import lombok.Data;

@Data
public class PromoCodeDTO {
    private String id;
    private String code;
    private String description;
    private String discountType;
    private Double discountValue;
    private Integer maxUses;
    private Integer usedCount;
    private Integer userLimit;
    private Double minPurchaseAmount;
    private String startDate; // keep as String for JSON mapping
    private String endDate;
    private boolean active;
    private Integer createdBy;
    private String createdAt;
    private String updatedAt;
    private Integer appliesToCourseId;
    private boolean firstTimeOnly;
    private String platform;
    private boolean autoApply;
}
