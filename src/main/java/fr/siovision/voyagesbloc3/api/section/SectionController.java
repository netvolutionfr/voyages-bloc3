package fr.siovision.voyagesbloc3.api.section;

import fr.siovision.voyagesbloc3.api.section.dto.SectionRequest;
import fr.siovision.voyagesbloc3.api.section.dto.SectionResponse;
import fr.siovision.voyagesbloc3.application.service.SectionService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/sections")
public class SectionController {
    private final SectionService service;

    public SectionController(SectionService service) {
        this.service = service;
    }

    @GetMapping
    public List<SectionResponse> getAll() {
        return service.listSections();
    }

    @PostMapping
    @ResponseStatus(code = HttpStatus.CREATED)
    public SectionResponse create(@RequestBody SectionRequest section) {
        return service.createSection(section);
    }

    @GetMapping("/{id}")
    public SectionResponse getById(@PathVariable Long id) {
        return service.getSectionById(id);
    }

    @PutMapping("/{id}")
    public SectionResponse update(@PathVariable Long id, @RequestBody SectionRequest section) {
        return service.updateSection(id, section);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.deleteSection(id);
    }
}
