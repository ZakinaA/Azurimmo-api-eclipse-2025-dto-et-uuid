package bts.sio.azurimmo.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import bts.sio.azurimmo.dto.AppartementDto;
import bts.sio.azurimmo.model.Appartement;

@Mapper(componentModel = "spring")
public interface AppartementMapper {
    
    AppartementMapper INSTANCE = Mappers.getMapper(AppartementMapper.class);
    
    AppartementDto toDTO(Appartement appartement);
    
    Appartement toEntity(AppartementDto appartementDto);
}