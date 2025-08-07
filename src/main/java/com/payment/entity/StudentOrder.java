package com.payment.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collation = "Student_order")
@Data
public class StudentOrder {

    @Id
    private String id;
    private String name;
    private String email;
    private String gender;
    private String course;
    private String contact;
    private Long amount;
    private String razorPayOrderId;
    private String orderStatus;
}
