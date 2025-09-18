package co.com.pragma.sqs.listener;

import co.com.pragma.sqs.listener.dto.ReportMessageDTO;
import co.com.pragma.sqs.listener.mapper.ReportMessageDTOMapper;
import co.com.pragma.usecase.reports.ReportsUseCase;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.services.sqs.model.Message;

import java.util.function.Function;

@Service
@RequiredArgsConstructor
@Slf4j
public class SQSProcessor implements Function<Message, Mono<Void>> {
    private final ReportsUseCase reportsUseCase;
    private final ObjectMapper objectMapper;
    private final ReportMessageDTOMapper reportMessageDTOMapper;
    @Override
    public Mono<Void> apply(Message message) {
        log.info("Read message from queue with ID: {}", message.messageId());

        return Mono.fromCallable(() -> objectMapper.readValue(message.body(), ReportMessageDTO.class))
                .map(reportMessageDTOMapper::toModel)
                .doOnNext(re -> log.info("Mapped to Report model: {}", re.getTotalAmount()))
                .flatMap(report -> {
                    if(report.getTotalAmount() == null ) {
                        log.warn("Received report with null totalAmount");
                        return Mono.error(new IllegalArgumentException("Received report with null totalAmount, skipping update."));
                    }
                    return reportsUseCase.updateReport(report);
                })
                .then();
    }
}



