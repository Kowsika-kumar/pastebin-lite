package com.example.pastebin.util;

import java.util.UUID;

public class IdGenerator {
    public static String generate() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 8);
    }
}
