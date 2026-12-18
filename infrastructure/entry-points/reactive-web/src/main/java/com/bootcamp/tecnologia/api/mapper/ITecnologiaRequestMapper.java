package com.bootcamp.tecnologia.api.mapper;

import com.bootcamp.tecnologia.api.dto.request.TecnologiaRequestDto;
import com.bootcamp.tecnologia.model.tecnologia.Tecnologia;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface ITecnologiaRequestMapper {

    Tecnologia toTecnologia(TecnologiaRequestDto tecnologiaRequestDto);
}
