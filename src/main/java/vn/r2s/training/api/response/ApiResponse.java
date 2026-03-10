package vn.r2s.training.api.response;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class ApiResponse<T> {

    private int status;
    private String message;
    private T data;

    // pagination (optional)
    private Integer page;
    private Integer size;
    private Long totalElements;
    private Integer totalPages;

    private LocalDateTime timestamp;
}
