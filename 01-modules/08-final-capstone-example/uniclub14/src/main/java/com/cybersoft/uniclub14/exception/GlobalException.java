package com.cybersoft.uniclub14.exception;

import com.cybersoft.uniclub14.response.BaseResponse;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalException {

    @ExceptionHandler(exception = {RuntimeException.class})
    public ResponseEntity<?> handleException() {
        BaseResponse baseResponse =
                BaseResponse.builder().code(500).message("Lỗi logic code").build();

        return ResponseEntity.ok(baseResponse);
    }
}
