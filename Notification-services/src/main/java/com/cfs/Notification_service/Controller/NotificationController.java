package com.cfs.Notification_service.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class NotificationController {
//    @Autowired
//    private RestTemplate restTemplate;

    @Autowired
    private ProductApi productApi;

    @GetMapping("/notification")
    public String sendNotification(){
        return "Notification Sent Successfully";
    }

    @GetMapping("/email")
    public String sendEmail() {
        return "Email Sent Successfully";
    }

    @GetMapping("/notification/product")
    public String getProduct(){
        //return restTemplate.getForObject("http://localhost:8083/place", String.class);
        return productApi.placeOrder();
    }

}
