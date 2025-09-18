package co.com.pragma.dynamodb;

import co.com.pragma.dynamodb.helper.TemplateAdapterOperations;
import co.com.pragma.model.report.Report;
import co.com.pragma.model.report.gateways.ReportRepository;

import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbAsyncTable;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedAsyncClient;

import software.amazon.awssdk.enhanced.dynamodb.Key;

import software.amazon.awssdk.enhanced.dynamodb.model.QueryConditional;
import software.amazon.awssdk.enhanced.dynamodb.model.QueryEnhancedRequest;

import software.amazon.awssdk.services.dynamodb.DynamoDbAsyncClient;
import software.amazon.awssdk.services.dynamodb.model.AttributeValue;

import software.amazon.awssdk.services.dynamodb.model.UpdateItemRequest;

import java.math.BigDecimal;
import java.time.Instant;

import java.util.Map;



@Repository
public class DynamoDBTemplateAdapter extends TemplateAdapterOperations
<Report, String,  ReportEntity> implements ReportRepository{

    private final DynamoDbAsyncClient dynamoDbAsyncClient;
    public DynamoDBTemplateAdapter(DynamoDbEnhancedAsyncClient connectionFactory, ObjectMapper mapper, DynamoDbAsyncClient dynamoDbAsyncClient) {
        /**
         *  Could be use mapper.mapBuilder if your domain model implement builder pattern
         *  super(repository, mapper, d -> mapper.mapBuilder(d,ObjectModel.ObjectModelBuilder.class).build());
         *  Or using mapper.map with the class of the object model
         */
        super(connectionFactory, mapper, d -> mapper.map(d, Report.class ), "reports");
        this.dynamoDbAsyncClient = dynamoDbAsyncClient;
    }

    private static final String REPORT_ID = "MAIN_REPORT";

    // public Mono<List<Object /*domain model*/>> getEntityBySomeKeys(String partitionKey, String sortKey) {
    //     QueryEnhancedRequest queryExpression = generateQueryExpression(partitionKey, sortKey);
    //     return query(queryExpression);
    // }

    // public Mono<List<Object /*domain model*/>> getEntityBySomeKeysByIndex(String partitionKey, String sortKey) {
    //     QueryEnhancedRequest queryExpression = generateQueryExpression(partitionKey, sortKey);
    //     return queryByIndex(queryExpression, "secondary_index" /*index is optional if you define in constructor*/);
    // }

    private QueryEnhancedRequest generateQueryExpression(String partitionKey, String sortKey) {
        return QueryEnhancedRequest.builder()
                .queryConditional(QueryConditional.keyEqualTo(Key.builder().partitionValue(partitionKey).build()))
                .queryConditional(QueryConditional.sortGreaterThanOrEqualTo(Key.builder().sortValue(sortKey).build()))
                .build();
    }
/*
    @Override
    public Mono<Void> updateCount(BigDecimal amountToAdd) {
        Map<String, AttributeValue> key = Map.of(
                "id", AttributeValue.builder().s(REPORT_ID).build()
        );

        // Combinamos todos los valores necesarios para la expresión
        Map<String, AttributeValue> expressionAttributeValues = Map.of(
                ":inc", AttributeValue.builder().n("1").build(),
                ":amount", AttributeValue.builder().n(amountToAdd.toString()).build(),
                ":today", AttributeValue.builder().s(LocalDate.now().toString()).build()
        );

        // La expresión ahora contiene dos acciones ADD y una SET, separadas por espacios
        UpdateItemRequest updateRequest = UpdateItemRequest.builder()
                .tableName("reports")
                .key(key)
                .updateExpression("ADD quantity_accepted_petitions :inc, total_amount :amount SET last_updated = :today")
                .expressionAttributeValues(expressionAttributeValues)
                .build();

        return Mono.fromFuture(dynamoDbAsyncClient.updateItem(updateRequest))
                .then();


    }

    }*/

    @Override
    public Mono<Void> updateReport(BigDecimal amountToAdd) {
        /*Expression updateExpression = Expression.builder()
                .expression("ADD #qap :inc, #ta :amount SET #lu = :today")
                .expressionNames(Map.of(
                        "#qap", "quantity_accepted_petitions",
                        "#ta", "total_amount",
                        "#lu", "last_updated"
                ))
                .expressionValues(Map.of(
                        ":inc", AttributeValue.builder().n("1").build(),
                        ":amount", AttributeValue.builder().n(amountToAdd.toString()).build(),
                        ":today", AttributeValue.builder().s(LocalDate.now().toString()).build()
                ))
                .build();*/
        Map<String, AttributeValue> key = Map.of(
                "id", AttributeValue.builder().s(REPORT_ID).build()
        );
        Map<String, AttributeValue> values = Map.of(
                ":inc", AttributeValue.builder().n("1").build(),
                ":amount", AttributeValue.builder().n(amountToAdd.toString()).build(),
                ":today", AttributeValue.builder().s(Instant.now().toString()).build()
        );

        ReportEntity itemToUpdate = new ReportEntity();
        itemToUpdate.setId(REPORT_ID);

        UpdateItemRequest request = UpdateItemRequest.builder()
                .tableName("reports")
                .key(key)
                .updateExpression("ADD quantity_accepted_petitions :inc, total_amount :amount SET last_updated = :today")
                .expressionAttributeValues(values)
                .build();

        return Mono.fromFuture(dynamoDbAsyncClient.updateItem(request))
                .then();
    }

    @Override
    public Mono<Report> getReports() {
        return getById(REPORT_ID);
    }

    private DynamoDbAsyncTable<ReportEntity> getTable() {
        return table;
    }

}
