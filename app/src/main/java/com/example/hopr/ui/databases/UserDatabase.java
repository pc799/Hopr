package com.example.hopr.ui.databases;

import android.content.Context;
import android.os.AsyncTask;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.example.hopr.ui.dao.UserDao;
import com.example.hopr.ui.entities.User;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

import java.util.Objects;

@Database(entities = {User.class}, version = 5)
public abstract class UserDatabase extends RoomDatabase {
    private static UserDatabase instance;

    public abstract UserDao userDao();

    public static synchronized UserDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room
                    .databaseBuilder(context.getApplicationContext(), UserDatabase.class, "user_database")
                    .fallbackToDestructiveMigration()
                    //.addCallback(userCallback)
                    .build();
        }
        return instance;
    }

    /*private static UserDatabase.Callback userCallback = new UserDatabase.Callback() {
        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db) {
            super.onCreate(db);
            new PopulateAsyncTask(instance).execute();
        }
    };

    private static class PopulateAsyncTask extends AsyncTask<Void, Void, Void> {
        private UserDao userDao;

        private PopulateAsyncTask(UserDatabase db) {
            userDao = db.userDao();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            DatabaseReference userDB = FirebaseDatabase.getInstance().getReference().child("user");
            ValueEventListener listener = new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                    if(dataSnapshot.exists()) {
                        for(DataSnapshot childSnapshot: dataSnapshot.getChildren()) {
                            String phone = Objects.requireNonNull(childSnapshot.child("phone").getValue()).toString();
                            String name = Objects.requireNonNull(childSnapshot.child("name").getValue()).toString();
                            userDao.insert(new User(phone, name));
                        }
                    }
                }

                @Override
                public void onCancelled(@NonNull DatabaseError databaseError) {
                    Log.e("userDatabase.java","The read failed: " + databaseError.getCode());
                }
            };
            userDB.addListenerForSingleValueEvent(listener);
            userDB.removeEventListener(listener);
            //userDao.insert(new User("9999", "Sam"));
            return null;
        }
    }*/
}
