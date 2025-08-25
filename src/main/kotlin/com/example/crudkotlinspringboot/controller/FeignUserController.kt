package com.example.crudkotlinspringboot.controller

import com.example.crudkotlinspringboot.service.FeignUserService
import com.example.crudkotlinspringboot.model.User
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/feign/users")
class FeignUserController(private val feignService: FeignUserService) {

    @GetMapping
    fun all() = feignService.getAllUsersViaFeign()

    @GetMapping("/{id}")
    fun get(@PathVariable id: Long) = feignService.getUserByIdViaFeign(id)

    @PostMapping
    fun create(@RequestBody user: User) = feignService.createUserViaFeign(user)
}