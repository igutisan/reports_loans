package co.com.pragma.api.mapper;

import co.com.pragma.api.dto.ReportsResponseDTO;
import co.com.pragma.model.report.Report;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ReportDTOMapper {
    ReportsResponseDTO toDTO(Report report);
}
