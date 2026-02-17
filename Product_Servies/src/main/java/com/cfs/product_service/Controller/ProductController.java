package com.cfs.product_service.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {
    @Autowired
    private Environment environment;  //it will read the properties from application.properties file
    @GetMapping("/place")
        public String placeOrder(){
            String port = environment.getProperty("server.port");
            return "Order Placed Successfully"+" from port: "+port;
    }


}
