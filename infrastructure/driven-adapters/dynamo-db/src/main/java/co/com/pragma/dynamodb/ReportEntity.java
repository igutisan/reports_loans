package co.com.pragma.dynamodb;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.*;


@DynamoDbBean
public class ReportEntity {

    private String id;
    private Long quantityAcceptedPetitions;
    private BigDecimal totalAmount;
    private Instant lastUpdated;

    public ReportEntity() {
    }

    public ReportEntity(String id, Long quantityAcceptedPetitions, BigDecimal totalAmount, Instant lastUpdated) {
        this.id = id;
        this.quantityAcceptedPetitions = quantityAcceptedPetitions;
        this.totalAmount = totalAmount;
        this.lastUpdated = lastUpdated;
    }

    @DynamoDbPartitionKey
    @DynamoDbAttribute("id")
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

   
    @DynamoDbAttribute("quantity_accepted_petitions")
    public Long getQuantityAcceptedPetitions(){
        return this.quantityAcceptedPetitions;
    }

    public void setQuantityAcceptedPetitions(Long quantity){
       this.quantityAcceptedPetitions = quantity;
    }

  
    @DynamoDbAttribute("last_updated")
    public Instant getLastUpdated(){

        return this.lastUpdated;
    }

    public void setLastUpdated(Instant lastUpdated){
        this.lastUpdated = lastUpdated;
    }



    @DynamoDbAttribute("total_amount")

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }
}
