package fr.siovision.voyagesbloc3.infrastructure.mapper;

import fr.siovision.voyagesbloc3.api.student.dto.StudentRequest;
import fr.siovision.voyagesbloc3.api.student.dto.StudentResponse;
import fr.siovision.voyagesbloc3.infrastructure.persistence.entity.StudentEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface StudentMapper {
    StudentEntity toEntity(StudentRequest r);
    StudentResponse toResponse(StudentEntity e);
}
