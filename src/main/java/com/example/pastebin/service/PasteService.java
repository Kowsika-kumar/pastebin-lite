package com.example.pastebin.service;

import com.example.pastebin.dto.CreatePasteRequest;
import com.example.pastebin.exception.PasteNotFoundException;
import com.example.pastebin.model.Paste;
import com.example.pastebin.repository.PasteRepository;
import com.example.pastebin.util.IdGenerator;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class PasteService {

    private final PasteRepository repository;
    private final TimeProvider timeProvider;

    public PasteService(PasteRepository repository, TimeProvider timeProvider) {
        this.repository = repository;
        this.timeProvider = timeProvider;
    }

    public Paste create(CreatePasteRequest req) {
        Paste paste = new Paste();
        paste.setId(IdGenerator.generate());
        paste.setContent(req.getContent());
        paste.setCreatedAt(Instant.now());
        paste.setMaxViews(req.getMax_views());
        paste.setViewCount(0);

        if (req.getTtl_seconds() != null) {
            paste.setExpiresAt(Instant.now().plusSeconds(req.getTtl_seconds()));
        }

        return repository.save(paste);
    }
    public Paste fetchForView(String id, HttpServletRequest request) {
        Paste paste = repository.findById(id)
                .orElseThrow(PasteNotFoundException::new);

        Instant now = timeProvider.now(request);

        if (paste.isExpired(now) || paste.isViewLimitExceeded()) {
            repository.delete(id);
            throw new PasteNotFoundException();
        }

        return paste;
    }

    public Paste fetch(String id, HttpServletRequest request) {
        Paste paste = repository.findById(id)
                .orElseThrow(PasteNotFoundException::new);

        Instant now = timeProvider.now(request);

        if (paste.isExpired(now) || paste.isViewLimitExceeded()) {
            repository.delete(id);
            throw new PasteNotFoundException();
        }

        paste.setViewCount(paste.getViewCount() + 1);
        repository.save(paste);

        return paste;
    }
}
