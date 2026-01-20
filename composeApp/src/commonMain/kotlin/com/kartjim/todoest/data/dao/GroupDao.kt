package com.kartjim.todoest.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.kartjim.todoest.data.entity.Group

@Dao
interface GroupDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addGroup(group: Group)

    @Query("select * from todo_groups")
    suspend fun getGroups(): List<Group>
}
