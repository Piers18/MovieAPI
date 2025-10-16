package org.example.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ResponseBase<T> {
    private String message;
    private int code;
    private T data;
    
    public ResponseBase(String message, int code, T data) {
        this.message = message;
        this.code = code;
        this.data = data;
    }
}
