package com.example.pastebin.exception;

import com.example.pastebin.controller.PasteViewController;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@ControllerAdvice(assignableTypes = PasteViewController.class)
public class ViewExceptionHandler {

    @ExceptionHandler(PasteNotFoundException.class)
    public String notFound(Model model) {
        model.addAttribute("message", "Paste not found or expired");
        return "error";
    }
}
