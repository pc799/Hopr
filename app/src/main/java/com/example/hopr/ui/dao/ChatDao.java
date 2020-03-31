package com.example.hopr.ui.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.hopr.ui.entities.Chat;

@Dao
public interface ChatDao {
    @Insert
    long create(Chat chat);

    @Query("SELECT * FROM chat_table WHERE userId = :userId")
    Chat get(Long userId);

    @Update
    void update(Chat chat);
}
