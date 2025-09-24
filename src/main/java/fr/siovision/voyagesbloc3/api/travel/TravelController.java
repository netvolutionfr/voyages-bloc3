package fr.siovision.voyagesbloc3.api.travel;

import fr.siovision.voyagesbloc3.api.travel.dto.TravelRequest;
import fr.siovision.voyagesbloc3.api.travel.dto.TravelResponse;
import fr.siovision.voyagesbloc3.application.service.TravelService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/travels")
public class TravelController {
    private final TravelService service;

    public TravelController(TravelService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TravelResponse create(@RequestBody @Valid TravelRequest req) {
        return service.create(req);
    }

    @GetMapping("/{id}")
    public TravelResponse get(@PathVariable Long id) { return service.get(id); }

    @GetMapping
    public List<TravelResponse> list() { return service.list(); }

    @PutMapping("/{id}")
    public TravelResponse update(@PathVariable Long id, @RequestBody @Valid TravelRequest req) {
        return service.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}