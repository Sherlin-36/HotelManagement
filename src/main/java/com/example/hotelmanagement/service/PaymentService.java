package com.example.hotelmanagement.service;

import com.example.hotelmanagement.model.Payment;
import com.example.hotelmanagement.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PaymentService {
    @Autowired
    private PaymentRepository paymentRepository;
    public List<Payment> getAllPayments(){
        return paymentRepository.findAll();
    }
    public Optional<Payment> getPaymentById(Long id){
        return paymentRepository.findById(id);
    }
    public Payment savePayment(Payment payment){
        return paymentRepository.save(payment);

    }
    public Payment updatePayment(Long id,Payment paymentDetails){
        return paymentRepository.findById(id).map(existing->{
            existing.setMethod(paymentDetails.getMethod());
            existing.setAmount(paymentDetails.getAmount());
            existing.setCustomer(paymentDetails.getCustomer());
            return paymentRepository.save(existing);
        }).orElseThrow(()-> new RuntimeException("Payment not found"));
    }
    public void deletePayment(Long id){
        paymentRepository.deleteById(id);
    }
}
