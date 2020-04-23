package com.example.hopr.ui.databases;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import com.example.hopr.ui.converters.StringListConverter;
import com.example.hopr.ui.dao.ChatDao;
import com.example.hopr.ui.entities.Chat;

@Database(entities = {Chat.class}, version = 3)
@TypeConverters({StringListConverter.class})
public abstract class ChatDatabase extends RoomDatabase {

    private static ChatDatabase instance;
    public abstract ChatDao chatDao();

    public static synchronized ChatDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room
                    .databaseBuilder(context.getApplicationContext(), ChatDatabase.class, "chat_database")
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return instance;
    }
}
