package com.cognizant.DisbursementAndPaymentService.Response;

import com.cognizant.DisbursementAndPaymentService.Entity.Payment;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class PaymentResponse {
    private Long paymentId;
    private Long disbursementId;
    private Payment.PaymentMethod method;
    private BigDecimal amount;
    private String transactionReference;
    private String bankAccountNumber;
    private String walletId;
    private Payment.PaymentStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}