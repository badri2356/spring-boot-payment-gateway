package com.payment.repository;

import com.payment.entity.StudentOrder;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface StudentOrderRepository extends MongoRepository<StudentOrder,String > {
}
