package com.demo.ss12_b3;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Scanner;
@Component
public class HospitalComponent {
    @Value("${hospital.name}")
    private String name;

    @Value("${hospital.hotline}")
    private String hotline;

    @PostConstruct
    public void init() {
        System.out.println("Tên đơn vị: " + name);
        System.out.println("Số Hotline: " + hotline);
    }
}
