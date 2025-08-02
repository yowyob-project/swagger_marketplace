package com.yowyob.swagger_marketplace.dtos.request;

import com.yowyob.swagger_marketplace.enums.PaymentStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PaymentStatusUpdateRequestDTO {
    @NotNull(message = "Payment status is required")
    private PaymentStatus status;

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }
}