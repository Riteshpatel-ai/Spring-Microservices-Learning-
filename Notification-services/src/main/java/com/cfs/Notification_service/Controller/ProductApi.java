package com.cfs.Notification_service.Controller;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "PRODUCT-SERVICE")
public interface ProductApi {
    @GetMapping("/place")
    public String placeOrder();
}
