package com.example.hopr.ui.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.hopr.ui.entities.User;

import java.util.List;

@Dao
public interface UserDao {
    @Insert
    void insert(User user);

    @Query("SELECT * FROM user_table")
    public List<User> display();

    @Query("SELECT * FROM user_table WHERE phone LIKE :phone")
    public User equalTo(String phone);
}
