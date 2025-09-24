package fr.siovision.voyagesbloc3.application.service;

import fr.siovision.voyagesbloc3.api.section.dto.SectionRequest;
import fr.siovision.voyagesbloc3.api.section.dto.SectionResponse;
import fr.siovision.voyagesbloc3.infrastructure.mapper.SectionMapper;
import fr.siovision.voyagesbloc3.infrastructure.mapper.StudentMapper;
import fr.siovision.voyagesbloc3.infrastructure.persistence.SectionRepository;
import fr.siovision.voyagesbloc3.infrastructure.persistence.entity.SectionEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SectionService {
    private final SectionRepository sectionRepo;
    private final SectionMapper sectionMapper;

    public SectionService(SectionRepository sectionRepo, SectionMapper sectionMapper) {
        this.sectionRepo = sectionRepo;
        this.sectionMapper = sectionMapper;
    }

    public SectionResponse createSection(SectionRequest request) {
        SectionEntity section = sectionMapper.toEntity(request);
        SectionEntity savedSection = sectionRepo.save(section);
        return sectionMapper.toResponse(savedSection);
    }

    public SectionResponse getSectionById(Long id) {
        return sectionRepo.findById(id)
                .map(sectionMapper::toResponse)
                .orElse(null);
    }

    public SectionResponse updateSection(Long id, SectionRequest request) {
        return sectionRepo.findById(id).map(existingSection -> {
            SectionEntity updatedSection = sectionMapper.toEntity(request);
            updatedSection.setId(existingSection.getId());
            SectionEntity savedSection = sectionRepo.save(updatedSection);
            return sectionMapper.toResponse(savedSection);
        }).orElse(null);
    }

    public void deleteSection(Long id) {
        sectionRepo.deleteById(id);
    }

    public List<SectionResponse> listSections() {
        List<SectionEntity> sections = sectionRepo.findAll();
        return sections.stream()
                .map(sectionMapper::toResponse)
                .toList();
    }
}
