package com.uniquehire.cafe.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
@Data
@NoArgsConstructor
@AllArgsConstructor

public class OrderResponseDTO {
    private Long id;
    private String orderNumber;
    private String tableName;
    private String createdBy;
    private LocalDateTime createdAt;
    private String updatedBy;
    private LocalDateTime updatedAt;

    private List<OrderDetailsDTO> orderDetails;

    public void add(OrderResponseDTO orderResponseDTO) {
    }
}
