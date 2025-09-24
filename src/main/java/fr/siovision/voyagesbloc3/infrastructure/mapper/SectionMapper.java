package fr.siovision.voyagesbloc3.infrastructure.mapper;

import fr.siovision.voyagesbloc3.api.section.dto.SectionRequest;
import fr.siovision.voyagesbloc3.api.section.dto.SectionResponse;
import fr.siovision.voyagesbloc3.infrastructure.persistence.entity.SectionEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface SectionMapper {
    SectionEntity toEntity(SectionRequest request);
    SectionResponse toResponse(SectionEntity entity);
}
