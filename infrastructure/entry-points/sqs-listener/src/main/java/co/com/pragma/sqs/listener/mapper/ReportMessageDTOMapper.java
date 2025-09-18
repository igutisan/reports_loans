package co.com.pragma.sqs.listener.mapper;

import co.com.pragma.model.report.Report;
import co.com.pragma.sqs.listener.dto.ReportMessageDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
@JsonIgnoreProperties(ignoreUnknown = true)
public interface ReportMessageDTOMapper {

    @Mapping(source = "loanAmount", target = "totalAmount")
    Report toModel(ReportMessageDTO reportMessageDTO);
}
