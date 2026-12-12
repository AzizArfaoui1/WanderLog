package com.wanderlog.api.Controllers;

import com.wanderlog.api.DTO.Request.VisitMediaRequestDTO;
import com.wanderlog.api.DTO.Response.VisitMediaResponseDTO;
import com.wanderlog.api.Services.VisitMediaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/visit-medias")
public class VisitMediaController {
    private final VisitMediaService service;

    @GetMapping
    public List<VisitMediaResponseDTO> retrieveAll() {
        return service.retrieveAllVisitMedias();
    }

    @GetMapping("/{id}")
    public VisitMediaResponseDTO retrieve(@PathVariable Long id) {
        return service.retrieveVisitMedia(id);
    }

    @PostMapping
    public VisitMediaResponseDTO add(@RequestBody VisitMediaRequestDTO request) {
        return service.addVisitMedia(request);
    }

    @PutMapping("/{id}")
    public VisitMediaResponseDTO modify(@PathVariable Long id, @RequestBody VisitMediaRequestDTO request) {
        return service.modifyVisitMedia(id, request);
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable Long id) {
        service.removeVisitMedia(id);
    }
}