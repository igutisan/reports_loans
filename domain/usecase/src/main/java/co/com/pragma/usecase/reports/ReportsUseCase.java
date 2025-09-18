package co.com.pragma.usecase.reports;

import co.com.pragma.model.report.Report;
import co.com.pragma.model.report.gateways.ReportRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;


@RequiredArgsConstructor

public class ReportsUseCase {

    private final ReportRepository reportRepository;


     public Mono<Void> updateReport(Report report) {
        return reportRepository.updateReport(report.getTotalAmount());
    }


    public Mono<Report> getReport() {
        System.out.println("Fetching report...");
        return reportRepository.getReports();
    }


}
