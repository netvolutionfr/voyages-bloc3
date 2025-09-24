package fr.siovision.voyagesbloc3.application.service;

import fr.siovision.voyagesbloc3.api.travel.dto.TravelRequest;
import fr.siovision.voyagesbloc3.api.travel.dto.TravelResponse;
import fr.siovision.voyagesbloc3.infrastructure.mapper.TravelMapper;
import fr.siovision.voyagesbloc3.infrastructure.persistence.SectionRepository;
import fr.siovision.voyagesbloc3.infrastructure.persistence.TravelRepository;
import fr.siovision.voyagesbloc3.infrastructure.persistence.entity.TravelEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
public class TravelService {
    private final TravelRepository travelRepo;
    private final SectionRepository sectionRepo;
    private final TravelMapper mapper;

    public TravelService(TravelRepository travelRepo, SectionRepository sectionRepo, TravelMapper mapper) {
        this.travelRepo = travelRepo;
        this.sectionRepo = sectionRepo;
        this.mapper = mapper;
    }

    public TravelResponse create(TravelRequest request) {
        TravelEntity entity = mapper.toEntity(request);
        if (request.sectionId() != null) {
            sectionRepo.findById(request.sectionId()).ifPresent(entity::setSection);
        }
        TravelEntity savedEntity = travelRepo.save(entity);
        return mapper.toResponse(savedEntity);
    }

    public TravelResponse get(Long id) {
        return travelRepo.findById(id).map(mapper::toResponse).orElse(null);
    }

    public List<TravelResponse> list() {
        return travelRepo.findAll().stream().map(mapper::toResponse).toList();
    }

    public TravelResponse update(Long id, TravelRequest request) {
        return travelRepo.findById(id).map(entity -> {
            mapper.toEntity(request, entity);
            if (request.sectionId() != null) {
                sectionRepo.findById(request.sectionId()).ifPresent(entity::setSection);
            } else {
                entity.setSection(null);
            }
            TravelEntity updatedEntity = travelRepo.save(entity);
            return mapper.toResponse(updatedEntity);
        }).orElse(null);
    }

    public void delete(@PathVariable Long id) {
        travelRepo.deleteById(id);
    }
}
