package com.example.hopr.ui.repositories;

import android.app.Application;
import android.os.AsyncTask;
import android.util.Log;

import com.example.hopr.ui.dao.UserDao;
import com.example.hopr.ui.databases.UserDatabase;
import com.example.hopr.ui.entities.User;

import java.util.List;
import java.util.concurrent.ExecutionException;

public class UserRepository {
    private UserDao userDao;
    //private List<User> users;

    public UserRepository(Application application) {
        UserDatabase userDatabase = UserDatabase.getInstance(application);
        userDao = userDatabase.userDao();
        //users = userDao.display();
    }

    //API Methods to access database methods
    public long insert(User user) throws ExecutionException, InterruptedException {
        return new InsertAsyncTask(userDao).execute(user).get();
    }

    public List<User> display() throws ExecutionException, InterruptedException {
        return new DisplayAsyncTask(userDao).execute().get();
    }

    public int find(String phone) throws ExecutionException, InterruptedException {
        return new FindAsyncTask(userDao).execute(phone).get();
    }

    public long getId(String phone) throws ExecutionException, InterruptedException {
        return new GetIdAsyncTask(userDao).execute(phone).get();
    }

    //Async Tasks
    private static class GetIdAsyncTask extends AsyncTask<String, Void, Long> {
        private UserDao userDao;

        private GetIdAsyncTask(UserDao userDao) {
            this.userDao = userDao;
        }

        @Override
        protected Long doInBackground(String... phones) {
            return userDao.getId(phones[0]);
        }
    }

    private static class FindAsyncTask extends AsyncTask<String, Void, Integer> {
        private UserDao userDao;

        private FindAsyncTask(UserDao userDao) {
            this.userDao = userDao;
        }

        @Override
        protected Integer doInBackground(String... phones) {
            return userDao.find(phones[0]);
        }
    }

    private static class DisplayAsyncTask extends AsyncTask<Void, Void, List<User>> {
        private UserDao userDao;

        private DisplayAsyncTask(UserDao userDao) {
            this.userDao = userDao;
        }

        @Override
        protected List<User> doInBackground(Void... voids) {
            return userDao.display();
        }
    }

    private static class InsertAsyncTask extends AsyncTask<User, Void, Long> {
        private UserDao userDao;

        private InsertAsyncTask(UserDao userDao) {
            this.userDao = userDao;
        }

        @Override
        protected Long doInBackground(User... users) {
            return userDao.insert(users[0]);
        }
    }
}
