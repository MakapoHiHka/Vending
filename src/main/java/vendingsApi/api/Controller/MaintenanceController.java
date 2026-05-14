package vendingsApi.api.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vendingsApi.api.DTO.MaintenanceRequest;
import vendingsApi.api.DTO.MaintenanceResponse;
import vendingsApi.api.Service.MaintenanceService;

import java.util.List;
import java.util.logging.Logger;

@RestController
@RequestMapping("/api/maintenance")
@RequiredArgsConstructor
public class MaintenanceController {
    private final MaintenanceService service;

    @GetMapping public ResponseEntity<List<MaintenanceResponse>> getAll() { return ResponseEntity.ok(service.findAll()); }
    @GetMapping("/{id}") public ResponseEntity<MaintenanceResponse> getById(@PathVariable Long id) { return ResponseEntity.ok(service.findById(id)); }
    @PostMapping public ResponseEntity<MaintenanceResponse> create(@Valid @RequestBody MaintenanceRequest dto) { return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto)); }
    @PutMapping("/{id}") public ResponseEntity<MaintenanceResponse> update(@PathVariable Long id, @Valid @RequestBody MaintenanceRequest dto) { return ResponseEntity.ok(service.update(id, dto)); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}