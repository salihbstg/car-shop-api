package com.bastug.authservice.exception;

import java.time.LocalDate;

public record ErrorResponse(
        String message,
        LocalDate timeStamp,
        int status
) {
}
