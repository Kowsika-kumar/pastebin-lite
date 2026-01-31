package com.example.pastebin.exception;

import com.example.pastebin.controller.PasteApiController;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestControllerAdvice(assignableTypes = PasteApiController.class)
public class ApiExceptionHandler {

    @ExceptionHandler(PasteNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> notFound() {
        return Map.of("error", "Paste not found");
    }
}
