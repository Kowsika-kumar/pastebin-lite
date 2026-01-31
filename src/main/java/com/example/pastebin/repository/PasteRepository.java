package com.example.pastebin.repository;

import com.example.pastebin.model.Paste;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class PasteRepository {

    private final Map<String, Paste> store = new ConcurrentHashMap<>();

    public Paste save(Paste paste) {
        store.put(paste.getId(), paste);
        return paste;
    }

    public Optional<Paste> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    public void delete(String id) {
        store.remove(id);
    }
}

