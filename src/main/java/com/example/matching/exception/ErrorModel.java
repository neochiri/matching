package com.example.matching.exception;

import java.util.List;


public record ErrorModel(
        String message,
        List<String> details
) {
}
