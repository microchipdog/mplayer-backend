package com.microchipdog.mplayer.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.RestClientException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.microchipdog.mplayer.search.exception.UnsupportedProviderException;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(UnsupportedProviderException.class)
    public ProblemDetail handleUnsupportedProvider(UnsupportedProviderException e) {
        return ProblemDetail.forStatusAndDetail(
            HttpStatus.BAD_REQUEST,
            e.getMessage()
        );
    }

    @ExceptionHandler(RestClientException.class)
    public ProblemDetail handleProviderFailure() {
        return ProblemDetail.forStatusAndDetail(
            HttpStatus.BAD_GATEWAY,
            "External provider request failed"
        );
    }
}
