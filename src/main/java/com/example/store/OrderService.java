package com.example.store;

//import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    public void setPaymentService(PaymentService paymentService) {
        //initialize
        this.paymentService = paymentService;
    }

    //store paymentService obj in a field in this class
    //declare a private field
    private PaymentService paymentService;
    /*
    constructor
     inject dependency as an argument to the constructor
        public OrderService(PaymentService paymentService) {
            //initialize
            this.paymentService = paymentService;
        }
    */

    public void placeOrder() {
        //var paymentService = new StripePaymentService ();
        paymentService.processPayment(10);
    }
}
