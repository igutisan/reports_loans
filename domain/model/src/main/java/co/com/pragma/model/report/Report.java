package co.com.pragma.model.report;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.Instant;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Report {
    private String id;
    private Long quantityAcceptedPetitions;
    private BigDecimal totalAmount;
    private Instant lastUpdated;

}
