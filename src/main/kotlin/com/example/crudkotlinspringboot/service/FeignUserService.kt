package com.example.crudkotlinspringboot.service

import com.example.crudkotlinspringboot.client.UserClient
import com.example.crudkotlinspringboot.model.User
import org.springframework.stereotype.Service

@Service
class FeignUserService(private val userClient: UserClient) {

    fun getAllUsersViaFeign(): List<User> {
        return userClient.getUsers()
    }

    fun getUserByIdViaFeign(id: Long): User {
        return userClient.getUserById(id)
    }

    fun createUserViaFeign(user: User): User {
        return userClient.createUser(user)
    }
}
