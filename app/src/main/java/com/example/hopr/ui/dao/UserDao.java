package com.example.hopr.ui.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.hopr.ui.entities.User;

import java.util.List;

@Dao
public interface UserDao {
    @Insert
    Long insert(User user);

    @Query("SELECT * FROM user_table")
    List<User> display();

    @Query("SELECT COUNT(*) FROM user_table WHERE phone LIKE :phone")
    int find(String phone);

    @Query("SELECT id FROM user_table WHERE phone LIKE :phone")
    long getId(String phone);

    @Query("SELECT UUID FROM user_table WHERE id LIKE :userId")
    String getUUID(long userId);

    @Update
    void update(User user);

    @Query("SELECT * FROM user_table WHERE phone LIKE :phone")
    User getUser(String phone);
}
