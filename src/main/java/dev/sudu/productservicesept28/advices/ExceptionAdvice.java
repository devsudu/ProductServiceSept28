package dev.sudu.productservicesept28.advices;

import dev.sudu.productservicesept28.dtos.ApiResponse;
import dev.sudu.productservicesept28.models.Status;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionAdvice {
    @ExceptionHandler(Exception.class)
    public ApiResponse<Object> handleException(Exception ex) {
        return new ApiResponse<>(Status.ERROR.toString(), HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage());
    }
}
