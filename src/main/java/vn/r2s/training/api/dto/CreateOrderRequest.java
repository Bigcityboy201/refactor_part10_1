package vn.r2s.training.api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class CreateOrderRequest {

    @Email
    @NotBlank
    public String customerEmail;

    // intentionally bad design: "vip", "new", "default" string magic
    public String customerType;

    @NotEmpty
    @Valid
    public List<OrderItemRequest> items;

    // intentionally: discountCode is string-based, lots of if-else in service
    public String discountCode;
}