package com.wanderlog.api.Controllers;

import com.wanderlog.api.DTO.Request.VisitRequestDTO;
import com.wanderlog.api.DTO.Response.VisitResponseDTO;
import com.wanderlog.api.Services.VisitService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/visits")
public class VisitController {
    private final VisitService service;

    @GetMapping
    public List<VisitResponseDTO> retrieveAll() {
        return service.retrieveAllVisits();
    }

    @GetMapping("/{id}")
    public VisitResponseDTO retrieve(@PathVariable Long id) {
        return service.retrieveVisit(id);
    }

    @PostMapping
    public VisitResponseDTO add(@RequestBody VisitRequestDTO request) {
        return service.addVisit(request);
    }

    @PutMapping("/{id}")
    public VisitResponseDTO modify(@PathVariable Long id, @RequestBody VisitRequestDTO request) {
        return service.modifyVisit(id, request);
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable Long id) {
        service.removeVisit(id);
    }
}