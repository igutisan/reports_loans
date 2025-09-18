package co.com.pragma.api;

import co.com.pragma.api.mapper.ReportDTOMapper;
import co.com.pragma.usecase.reports.ReportsUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@Slf4j
@RequiredArgsConstructor
public class Handler {

    private final ReportsUseCase reportsUseCase;
    private final ReportDTOMapper reportMapper;

    @PreAuthorize("hasRole('ADMIN')")
    public Mono<ServerResponse> listenGetCountReport(ServerRequest serverRequest) {
        return reportsUseCase.getReport()
                .map(reportMapper::toDTO)
                .flatMap(reportResult ->
                        ServerResponse.ok()
                                .contentType(MediaType.APPLICATION_JSON)
                                .bodyValue(reportResult)
                )
                .doOnSuccess(response -> log.info("Report fetched successfully"))
                .doOnError(e -> log.error("Error fetching report", e));
    }

}
