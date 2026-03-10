package vn.r2s.training.api.validator;

public interface Validator<T> {
    void validate(T request);
}