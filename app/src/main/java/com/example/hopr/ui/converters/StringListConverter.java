package com.example.hopr.ui.converters;

import androidx.room.TypeConverter;

import com.example.hopr.ui.models.Message;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class StringListConverter {
    //JSON to String List
    @TypeConverter
    public static ArrayList<Message> fromString(String value) {
        Type listType = new TypeToken<ArrayList<Message>>() {}.getType();
        return new Gson().fromJson(value, listType);
    }

    //String List to JSON
    @TypeConverter
    public static String fromMessageList(ArrayList<Message> list) {
        Gson gson = new Gson();
        return gson.toJson(list);
    }
}
