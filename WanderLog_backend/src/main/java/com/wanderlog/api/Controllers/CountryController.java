package com.wanderlog.api.Controllers;

import com.wanderlog.api.DTO.Request.CountryRequestDTO;
import com.wanderlog.api.DTO.Response.CountryResponseDTO;
import com.wanderlog.api.Services.CountryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/countries")
public class CountryController {
    private final CountryService service;

    @GetMapping
    public List<CountryResponseDTO> retrieveAll() {
        return service.retrieveAllCountries();
    }

    @GetMapping("/{id}")
    public CountryResponseDTO retrieve(@PathVariable Long id) {
        return service.retrieveCountry(id);
    }

    @PostMapping
    public CountryResponseDTO add(@RequestBody CountryRequestDTO request) {
        return service.addCountry(request);
    }

    @PutMapping("/{id}")
    public CountryResponseDTO modify(@PathVariable Long id, @RequestBody CountryRequestDTO request) {
        return service.modifyCountry(id, request);
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable Long id) {
        service.removeCountry(id);
    }
}