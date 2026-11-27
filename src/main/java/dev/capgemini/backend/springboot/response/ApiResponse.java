package dev.capgemini.backend.springboot.response;

public record ApiResponse(String message,
                          Object data) {
}
