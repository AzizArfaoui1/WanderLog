package com.wanderlog.api.Controllers;

import com.wanderlog.api.DTO.Request.PlaceRequestDTO;
import com.wanderlog.api.DTO.Response.PlaceResponseDTO;
import com.wanderlog.api.Services.PlaceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/places")
public class PlaceController {
    private final PlaceService service;

    @GetMapping
    public List<PlaceResponseDTO> retrieveAll() {
        return service.retrieveAllPlaces();
    }

    @GetMapping("/{id}")
    public PlaceResponseDTO retrieve(@PathVariable Long id) {
        return service.retrievePlace(id);
    }

    @PostMapping
    public PlaceResponseDTO add(@RequestBody PlaceRequestDTO request) {
        return service.addPlace(request);
    }

    @PutMapping("/{id}")
    public PlaceResponseDTO modify(@PathVariable Long id, @RequestBody PlaceRequestDTO request) {
        return service.modifyPlace(id, request);
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable Long id) {
        service.removePlace(id);
    }
}