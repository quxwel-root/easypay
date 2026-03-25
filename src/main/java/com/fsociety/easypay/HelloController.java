package com.fsociety.easypay;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class HelloController {

    @Autowired
    private PaymentRepository paymentRepository;

    @PostMapping("/pay")
    public Object pay(@RequestBody Payment payment) {
        if (payment.getAmount() <= 0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Сума має бути більшою за нуль");
        }
        Payment processed = new Payment(
                "PAY-" + System.currentTimeMillis(),
                payment.getAmount(),
                payment.getCurrency(),
                "PAID"
        );
        return paymentRepository.save(processed);
    }

    @GetMapping("/history")
    public Iterable<Payment> getAll() {
        return paymentRepository.findAll();
    }

    @GetMapping("/history/today")
    public List<Payment> getTodayHistory() {
        LocalDate today = LocalDate.now();
        return ((List<Payment>) paymentRepository.findAll()).stream()
                .filter(p -> p.getCreatedAt().toLocalDate().equals(today))
                .collect(Collectors.toList());
    }

    @GetMapping("/payment/{id}")
    public Object getById(@PathVariable String id) {
        return paymentRepository.findById(id)
                .map(Object.class::cast)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body("Платіж не знайдено"));
    }

    @PutMapping("/payment/{id}/refund")
    public Object refund(@PathVariable String id) {
        return paymentRepository.findById(id).map(payment -> {
            payment.setStatus("REFUNDED");
            return (Object) paymentRepository.save(payment);
        }).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body("Платіж для повернення не знайдено"));
    }

    @DeleteMapping("/payment/{id}")
    public String delete(@PathVariable String id) {
        if (paymentRepository.existsById(id)) {
            paymentRepository.deleteById(id);
            return "Платіж " + id + " видалено успішно";
        }
        return "Немає такого платежу";
    }
}