package bts.sio.azurimmo.mapper;

import org.mapstruct.Mapper;
import bts.sio.azurimmo.dto.BatimentDto;
import bts.sio.azurimmo.model.Batiment;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import bts.sio.azurimmo.dto.BatimentDto;
import bts.sio.azurimmo.model.Batiment;

@Mapper(componentModel = "spring", uses = {AppartementMapper.class})
public interface BatimentMapper {
    
    BatimentMapper INSTANCE = Mappers.getMapper(BatimentMapper.class);
    
    BatimentDto toDTO(Batiment batiment);
    
    Batiment toEntity(BatimentDto batimentDto);
}