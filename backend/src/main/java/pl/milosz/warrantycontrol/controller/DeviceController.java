package pl.milosz.warrantycontrol.controller;

import pl.milosz.warrantycontrol.model.Device;
import pl.milosz.warrantycontrol.repository.DeviceRepository;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import pl.milosz.warrantycontrol.dto.DeviceRequest;

@RestController
@RequestMapping("/api/devices")
public class DeviceController {

    private final DeviceRepository deviceRepository;

    public DeviceController(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    @GetMapping
    public List<Device> getAllDevices() {
        return deviceRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Device> getDeviceById(@PathVariable Long id) {
        return deviceRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Device> createDevice(@Valid @RequestBody DeviceRequest request) {
        Device device = new Device(
                request.getName(),
                request.getStore(),
                request.getPurchaseDate(),
                request.getWarrantyMonths()
        );

        Device savedDevice = deviceRepository.save(device);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedDevice);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Device> updateDevice(
            @PathVariable Long id,
            @Valid @RequestBody DeviceRequest request) {

        return deviceRepository.findById(id)
                .map(existingDevice -> {
                    existingDevice.setName(request.getName());
                    existingDevice.setStore(request.getStore());
                    existingDevice.setPurchaseDate(request.getPurchaseDate());
                    existingDevice.setWarrantyMonths(request.getWarrantyMonths());

                    Device savedDevice = deviceRepository.save(existingDevice);
                    return ResponseEntity.ok(savedDevice);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDevice(@PathVariable Long id) {
        if (!deviceRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        deviceRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public List<Device> searchDevices(@RequestParam String name) {
        return deviceRepository.findByNameContainingIgnoreCase(name);
    }
}