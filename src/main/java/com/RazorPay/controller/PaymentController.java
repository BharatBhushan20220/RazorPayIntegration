package com.RazorPay.controller;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Controller
public class PaymentController{

    @Value("${razorpay.key_id}")
    private String key;

    @Autowired
    private RazorpayClient razorpayClient;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/createOrder")
    public String createOrder(@RequestParam("amount") int amount, Model model) throws RazorpayException {
        JSONObject orderRequest = new JSONObject();
        orderRequest.put("amount", amount * 100); // amount in paise
        orderRequest.put("currency", "INR");
        orderRequest.put("receipt", "txn_" + UUID.randomUUID());

        Order order = razorpayClient.orders.create(orderRequest);

        model.addAttribute("orderId", order.get("id"));
        model.addAttribute("amount", amount * 100);
        model.addAttribute("key", key);

        return "checkout";
    }


}
