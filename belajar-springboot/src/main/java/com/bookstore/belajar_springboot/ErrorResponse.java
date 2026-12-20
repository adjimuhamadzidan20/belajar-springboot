package com.bookstore.belajar_springboot;

import java.util.List;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ErrorResponse {

    // response error
    private String message;
    private Map<String, List<String>> errors;
}
