package vn.r2s.training.api.service;

public interface Notifier {
    void sendEmail(String to, String content);
}
