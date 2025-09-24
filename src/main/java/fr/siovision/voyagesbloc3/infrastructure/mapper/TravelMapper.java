package fr.siovision.voyagesbloc3.infrastructure.mapper;

import fr.siovision.voyagesbloc3.api.travel.dto.TravelRequest;
import fr.siovision.voyagesbloc3.api.travel.dto.TravelResponse;
import fr.siovision.voyagesbloc3.infrastructure.persistence.entity.TravelEntity;
import org.mapstruct.*;

@Mapper(componentModel = "spring", uses= {SectionMapper.class})
public interface TravelMapper {
    TravelEntity toEntity(TravelRequest r);
    TravelResponse toResponse(TravelEntity e);
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toEntity(TravelRequest r, @MappingTarget TravelEntity e);
}
