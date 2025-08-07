package com.payment.controller;

import com.payment.entity.StudentOrder;
import com.payment.service.StudentOrderService;
import com.razorpay.RazorpayException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class StudentController {

    private final StudentOrderService studentOrderService;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping(value = "/submit-order", consumes = "application/json", produces = "application/json")
    @ResponseBody
    public ResponseEntity<StudentOrder> submitOrder(@RequestBody StudentOrder studentOrder) throws RazorpayException {
        return ResponseEntity.ok(studentOrderService.createOrder(studentOrder));
    }
}
