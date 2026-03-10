package vn.r2s.training.api.domain;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class DiscountStrategyFactory {

    private final Map<String, DiscountStrategy> codeStrategies = new HashMap<>();
    private final Map<String, DiscountStrategy> customerStrategies = new HashMap<>();

    public DiscountStrategyFactory(List<DiscountStrategy> strategies) {
        for (DiscountStrategy strategy : strategies) {
            if (strategy.kind() == DiscountKind.CODE) {
                codeStrategies.put(normalizeCodeKey(strategy.key()), strategy);
                continue;
            }

            if (strategy.kind() == DiscountKind.CUSTOMER_TYPE) {
                customerStrategies.put(normalizeCustomerTypeKey(strategy.key()), strategy);
            }
        }
    }

    public DiscountStrategy getCodeStrategy(String code) {
        if (code == null) return null;
        return codeStrategies.get(normalizeCodeKey(code));
    }

    public DiscountStrategy getCustomerStrategy(String customerType) {
        if (customerType == null) return null;
        return customerStrategies.get(normalizeCustomerTypeKey(customerType));
    }

    private String normalizeCodeKey(String code) {
        return code == null ? null : code.toUpperCase();
    }

    private String normalizeCustomerTypeKey(String customerType) {
        return customerType == null ? null : customerType.toLowerCase();
    }
}