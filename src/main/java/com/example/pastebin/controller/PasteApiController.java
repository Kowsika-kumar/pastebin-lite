package com.example.pastebin.controller;

import com.example.pastebin.dto.CreatePasteRequest;
import com.example.pastebin.dto.CreatePasteResponse;
import com.example.pastebin.dto.PasteResponse;
import com.example.pastebin.model.Paste;
import com.example.pastebin.service.PasteService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pastes")
public class PasteApiController {

    private final PasteService service;

    public PasteApiController(PasteService service) {
        this.service = service;
    }

    @PostMapping
    public CreatePasteResponse create(@Valid @RequestBody CreatePasteRequest request,
                                      HttpServletRequest http) {
        Paste paste = service.create(request);
        String baseUrl = http.getRequestURL().toString().replace("/api/pastes", "");
        return new CreatePasteResponse(paste.getId(), baseUrl + "/p/" + paste.getId());
    }

    @GetMapping("/{id}")
    public PasteResponse fetch(@PathVariable String id, HttpServletRequest request) {
        Paste paste = service.fetch(id, request);

        Integer remaining = paste.getMaxViews() == null
                ? null
                : paste.getMaxViews() - paste.getViewCount();

        return new PasteResponse(
                paste.getContent(),
                remaining,
                paste.getExpiresAt()
        );
    }
}
