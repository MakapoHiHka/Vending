package vendingsApi.api.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vendingsApi.api.DTO.VendingMachineRequest;
import vendingsApi.api.DTO.VendingMachineResponse;
import vendingsApi.api.Service.VendingMachineService;

import java.util.List;

@RestController
@RequestMapping("/api/vending-machines")
@RequiredArgsConstructor
public class VendingMachineController {
    private final VendingMachineService service;

    @GetMapping
    public ResponseEntity<List<VendingMachineResponse>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VendingMachineResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<VendingMachineResponse> create(@Valid @RequestBody VendingMachineRequest dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VendingMachineResponse> update(@PathVariable Long id, @Valid @RequestBody VendingMachineRequest dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}