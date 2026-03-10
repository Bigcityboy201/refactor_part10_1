package vn.r2s.training.api.response;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.List;

public class ResponseFactory {

    // ===== OK =====
    public static <T> ResponseEntity<ApiResponse<T>> ok(T data) {
        return ResponseEntity.ok(
                ApiResponse.<T>builder()
                        .status(HttpStatus.OK.value())
                        .message("Success")
                        .data(data)
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

    // ===== CREATED =====
    public static <T> ResponseEntity<ApiResponse<T>> created(T data) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        ApiResponse.<T>builder()
                                .status(HttpStatus.CREATED.value())
                                .message("Created successfully")
                                .data(data)
                                .timestamp(LocalDateTime.now())
                                .build()
                );
    }

    // ===== PAGINATION =====
    public static <T> ResponseEntity<ApiResponse<List<T>>> page(Page<T> page) {

        return ResponseEntity.ok(
                ApiResponse.<List<T>>builder()
                        .status(HttpStatus.OK.value())
                        .message("Success")
                        .data(page.getContent())
                        .page(page.getNumber())
                        .size(page.getSize())
                        .totalElements(page.getTotalElements())
                        .totalPages(page.getTotalPages())
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }
}