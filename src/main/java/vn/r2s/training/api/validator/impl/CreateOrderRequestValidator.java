package vn.r2s.training.api.validator.impl;

import org.springframework.stereotype.Component;
import vn.r2s.training.api.dto.CreateOrderRequest;
import vn.r2s.training.api.exception.BadRequestException;
import vn.r2s.training.api.util.StringUtil;
import vn.r2s.training.api.validator.Validator;

@Component
public class CreateOrderRequestValidator implements Validator<CreateOrderRequest> {

    @Override
    public void validate(CreateOrderRequest request) {
        if (request == null) throw new BadRequestException("request is null");
        if (StringUtil.isBlank(request.customerEmail)) throw new BadRequestException("email is blank");
        if (request.items == null || request.items.isEmpty()) throw new BadRequestException("items empty");
    }
}
