package fr.siovision.voyagesbloc3.application.service;

import fr.siovision.voyagesbloc3.api.student.dto.StudentRequest;
import fr.siovision.voyagesbloc3.api.student.dto.StudentResponse;
import fr.siovision.voyagesbloc3.infrastructure.mapper.StudentMapper;
import fr.siovision.voyagesbloc3.infrastructure.persistence.StudentRepository;
import fr.siovision.voyagesbloc3.infrastructure.persistence.entity.StudentEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepo;
    private final StudentMapper studentMapper;


    public StudentService(StudentRepository studentRepo, StudentMapper studentMapper) {
        this.studentRepo = studentRepo;
        this.studentMapper = studentMapper;
    }

    public StudentResponse getStudentById(Long id) {
        StudentEntity studentEntity = studentRepo.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
        return studentMapper.toResponse(studentEntity);
    }

    public List<StudentResponse> getAllStudents() {
        List<StudentEntity> studentEntities = studentRepo.findAll();
        return studentEntities.stream().map(studentMapper::toResponse).toList();
    }

    public StudentResponse createStudent(StudentRequest studentRequest) {
        StudentEntity studentEntity = studentMapper.toEntity(studentRequest);
        if (studentEntity.getId() != null) {
            studentRepo.findById(studentEntity.getId()).ifPresent(existingStudent -> {
                throw new RuntimeException("Student with ID " + studentEntity.getId() + " already exists");
            });
        }
        StudentEntity savedEntity = studentRepo.save(studentEntity);
        return studentMapper.toResponse(savedEntity);
    }

    public StudentResponse updateStudent(Long id, StudentRequest studentRequest) {
        return studentRepo.findById(id).map(existingStudent -> {
            StudentEntity studentEntity = studentMapper.toEntity(studentRequest);
            studentEntity.setId(existingStudent.getId());
            StudentEntity updatedEntity = studentRepo.save(studentEntity);
            return studentMapper.toResponse(updatedEntity);
        }).orElseThrow(() -> new RuntimeException("Student not found"));
    }

    public void deleteStudent(@PathVariable Long id) {
        studentRepo.deleteById(id);
    }

}
