package com.cybersoft.assignjpa1.response;

import lombok.*;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BaseResponse<T> {

    @Builder.Default
    private int code = 200;

    @Builder.Default
    private String message = "Success";
    private T data;
    private Instant timestamp;

    public static <T> BaseResponse success(T data) {
        return BaseResponse
                .builder()
                .data(data)
                .timestamp(Instant.now())
                .build();
    }

    public static <T> BaseResponse success(T data, String message) {
        return BaseResponse
                .builder()
                .message(message)
                .data(data)
                .timestamp(Instant.now())
                .build();
    }

}
