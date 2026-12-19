package com.bootcamp.tecnologia.api.mapper;

import com.bootcamp.tecnologia.api.dto.response.TecnologiasDeCapacidadResponseDto;
import com.bootcamp.tecnologia.model.capacidadtecnologia.TecnologiasDeCapacidad;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface ITecnologiasDeCapacidadResponseMapper {

    TecnologiasDeCapacidadResponseDto toResponse(TecnologiasDeCapacidad tecnologiasDeCapacidad);
}
