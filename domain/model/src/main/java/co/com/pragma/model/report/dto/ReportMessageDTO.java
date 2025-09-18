package co.com.pragma.model.report.dto;


import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class ReportMessageDTO {
    private String petitionId;
    private BigDecimal totalAmount;
}
