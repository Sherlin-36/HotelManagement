package com.example.hotelmanagement.controller;

import com.example.hotelmanagement.model.Payment;
import com.example.hotelmanagement.service.PaymentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/Payments")
@CrossOrigin("*")
public class PaymentController {
    private final PaymentService paymentService;
    public PaymentController(PaymentService paymentService){
        this.paymentService=paymentService;
    }
    @GetMapping
    public List<Payment> getAllPaymemts(){
        return paymentService.getAllPayments();
    }
    @GetMapping("/{id}")
    public Payment getPaymentById(@PathVariable Long id){
        return paymentService.getPaymentById(id).orElseThrow(()->new RuntimeException("Payment not found"));
    }
    @PostMapping
    public Payment createPayment(@RequestBody Payment payment){
        return paymentService.savePayment(payment);
    }
    @PutMapping("/{id}")
    public Payment updatePayment(@PathVariable Long id,@RequestBody Payment payment){
        return paymentService.updatePayment(id,payment);
    }
    @DeleteMapping("/{id}")
    public void deletePayment(@PathVariable Long id){
        paymentService.deletePayment(id);
    }
}
