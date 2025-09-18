package co.com.pragma.sqs.listener.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.math.BigDecimal;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ReportMessageDTO(
        String petitionId,
        BigDecimal loanAmount
) {
}
// //"http://sqs.us-east-2.localhost.localstack.cloud:4566/000000000000/sample"