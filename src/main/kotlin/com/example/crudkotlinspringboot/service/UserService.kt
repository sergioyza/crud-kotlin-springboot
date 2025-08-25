package com.example.crudkotlinspringboot.service

import com.example.crudkotlinspringboot.model.User
import org.springframework.stereotype.Service

@Service
class UserService {

    fun getAll(): List<User> {
        // Dummy list
        return listOf(
            User(1, "Alice", "alice@example.com"),
            User(2, "Bob", "bob@example.com")
        )
    }

    fun getById(id: Long): User? {
        return getAll().find { it.id == id }
    }

    fun create(user: User): User {
        // Dummy create, devuelve el mismo usuario
        return user
    }
}
