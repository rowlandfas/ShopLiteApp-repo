package com.shoplite;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController

public class ShopLiteController {

    @GetMapping("/")

    public String home() {

        return "<h1>Welcome to ShopLite</h1>"

                + "<p>Local DevOps Capstone Application</p>";

    }

    @GetMapping("/products")

    public List<String> products() {

        return List.of(

                "Laptop",

                "Smartphone",

                "Headphones",

                "Keyboard",

                "Mouse"

        );

    }

    @GetMapping("/health")

    public String health() {

        return "ShopLite application is healthy";

    }

    @GetMapping("/version")

    public String version() {

        return "ShopLite version 1.0.0";

    }

}