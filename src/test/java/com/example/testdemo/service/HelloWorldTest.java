package com.example.testdemo.service;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class HelloWorldTest {

    @Resource
    private HelloWorld helloWorld;

    @Test
    void getHelloWorld() {
        helloWorld.getHelloWorld();
    }
}