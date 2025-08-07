package com.payment.service;

import com.payment.entity.StudentOrder;
import com.payment.repository.StudentOrderRepository;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import lombok.RequiredArgsConstructor;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentOrderService {

    private final StudentOrderRepository orderRepository;

    private RazorpayClient razorpayClient;

    @Value("${razorpay.key.id}")
    private String razorPayKey;

    @Value("${razorpay.secret.key}")
    private String razorPaySecret;

    public StudentOrder createOrder(StudentOrder studentOrder) throws RazorpayException {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("amount", studentOrder.getAmount() * 100);
        jsonObject.put("receipt", studentOrder.getEmail());
        jsonObject.put("currency", "INR");

        this.razorpayClient = new RazorpayClient(razorPayKey, razorPaySecret);
        Order order = razorpayClient.orders.create(jsonObject); // it will created on razorpay
        studentOrder.setOrderStatus(order.get("status"));
        studentOrder.setRazorPayOrderId(order.get("id"));
        return orderRepository.save(studentOrder);
    }
}