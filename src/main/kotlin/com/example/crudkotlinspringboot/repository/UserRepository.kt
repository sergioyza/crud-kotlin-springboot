package com.example.crudkotlinspringboot.repository

import com.example.crudkotlinspringboot.model.User
import org.springframework.data.jpa.repository.JpaRepository

interface UserRepository : JpaRepository<User, Long>