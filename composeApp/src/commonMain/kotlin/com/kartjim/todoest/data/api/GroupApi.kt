package com.kartjim.todoest.data.api

import com.kartjim.todoest.data.AppDatabase
import com.kartjim.todoest.data.entity.Group

object GroupApi {
    private val groupDao = AppDatabase.getDatabase().groupDao()

    suspend fun addGroup(
        name: String,
        description: String,
        icon: String
    ) {
        val newItem = Group(
            name = name,
            description = description,
            icon = icon,
        );
        groupDao.addGroup(newItem)
    }

    suspend fun getGroups(): List<Group> {
        return groupDao.getGroups()
    }
}