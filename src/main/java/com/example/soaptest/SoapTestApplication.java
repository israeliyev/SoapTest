package com.example.soaptest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SoapTestApplication {

    public static void main(String[] args) {
        SpringApplication.run(SoapTestApplication.class, args);
        System.out.println("salam");
        printWord("sss");
    }

    private static void printWord(String word) {
        System.out.println(word);
    }

    // this is soap
}
