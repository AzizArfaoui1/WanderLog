package com.wanderlog.api.Controllers;

import com.wanderlog.api.DTO.Request.CityRequestDTO;
import com.wanderlog.api.DTO.Response.CityResponseDTO;
import com.wanderlog.api.Services.CityService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/cities")
public class CityController {
    private final CityService service;

    @GetMapping
    public List<CityResponseDTO> retrieveAll() {
        return service.retrieveAllCities();
    }

    @GetMapping("/{id}")
    public CityResponseDTO retrieve(@PathVariable Long id) {
        return service.retrieveCity(id);
    }

    @PostMapping
    public CityResponseDTO add(@RequestBody CityRequestDTO request) {
        return service.addCity(request);
    }

    @PutMapping("/{id}")
    public CityResponseDTO modify(@PathVariable Long id, @RequestBody CityRequestDTO request) {
        return service.modifyCity(id, request);
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable Long id) {
        service.removeCity(id);
    }
}