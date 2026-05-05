package com.example.session15.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponse {
    private Long id;
    private Long userId;
    private String userEmail;
    private LocalDateTime createdDate;
    private String status;
    private BigDecimal totalMoney;
    private LocalDateTime updatedDate;
    private List<OrderItemResponse> items;
}
