package co.com.pragma.api.dto;

import java.math.BigDecimal;
import java.time.Instant;


public record ReportsResponseDTO(
        String id,
        Long quantityAcceptedPetitions,
        BigDecimal totalAmount,
        Instant lastUpdated
) {
}
