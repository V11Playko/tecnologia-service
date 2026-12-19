package com.bootcamp.tecnologia.api.mapper;

import com.bootcamp.tecnologia.api.dto.request.RegistroRequestDto;
import com.bootcamp.tecnologia.model.usuario.Usuario;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface IUsuarioRequestMapper {

    Usuario toUsuario(RegistroRequestDto registroRequestDto);
}
