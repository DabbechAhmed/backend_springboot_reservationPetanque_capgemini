package dev.capgemini.backend.springboot.response;

import com.fasterxml.jackson.annotation.JsonView;
import lombok.AllArgsConstructor;
import lombok.Builder;


@AllArgsConstructor
public class ApiResponse {
    private String message;
    private Object data;
}
