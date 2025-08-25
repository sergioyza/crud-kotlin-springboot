package com.example.crudkotlinspringboot.client

import com.example.crudkotlinspringboot.model.User
import org.springframework.cloud.openfeign.FeignClient
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody

@FeignClient(name = "user-client", url = "http://localhost:8080") // apuntando a tu app
interface UserClient {
    @GetMapping("/users")
    fun getUsers(): List<User>

    @GetMapping("/users/{id}")
    fun getUserById(@PathVariable id: Long): User

    @PostMapping("/users")
    fun createUser(@RequestBody user: User): User
}