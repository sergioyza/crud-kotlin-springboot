package com.example.crudkotlinspringboot

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.cloud.openfeign.EnableFeignClients

@SpringBootApplication
@EnableFeignClients
class CrudKotlinApplication

fun main(args: Array<String>) {
    runApplication<CrudKotlinApplication>(*args)
}