package com.example.hopr.ui.repositories;

import android.app.Application;
import android.os.AsyncTask;

import androidx.lifecycle.LiveData;

import com.example.hopr.ui.dao.ChatDao;
import com.example.hopr.ui.databases.ChatDatabase;
import com.example.hopr.ui.entities.Chat;
import com.example.hopr.ui.models.Message;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class ChatRepository {
    private ChatDao chatDao;
    private LiveData<List<Chat>> allChats;
    //private LiveData<Chat> liveChat;

    public ChatRepository(Application application) {
        ChatDatabase chatDatabase = ChatDatabase.getInstance(application);
        chatDao = chatDatabase.chatDao();
        allChats = chatDao.display();
    }

    //API to access database methods
    public void create(Chat chat) { new CreateAsyncTask(chatDao).execute(chat); }
    public void update(Chat chat) { new UpdateAsyncTask(chatDao).execute(chat); }
    public Chat get(long chatId) throws ExecutionException, InterruptedException {
        return new GetAsyncTask(chatDao).execute(chatId).get();
    }
    public LiveData<List<Chat>> display() {
        return allChats;
    }
    public LiveData<Chat> getLiveChat(long chatId) {
        return chatDao.getLiveChat(chatId);
    }
    public long getUserId(long chatId) throws ExecutionException, InterruptedException {
        return new GetUserIdAsyncTask(chatDao).execute(chatId).get();
    }

    //Async Tasks
    /*private static class DisplayAsyncTask extends AsyncTask<Void, Void, LiveData<List<Chat>>> {
        private ChatDao chatDao;

        private DisplayAsyncTask(ChatDao chatDao) {
            this.chatDao = chatDao;
        }

        @Override
        protected LiveData<List<Chat>> doInBackground(Void... voids) {
            return chatDao.display();
        }
    }*/

    private static class GetUserIdAsyncTask extends AsyncTask<Long, Void, Long> {
        private ChatDao chatDao;

        private GetUserIdAsyncTask(ChatDao chatDao) {
            this.chatDao = chatDao;
        }

        @Override
        protected Long doInBackground(Long... chatIds) {
            return chatDao.getUserId(chatIds[0]);
        }
    }

    private static class GetAsyncTask extends AsyncTask<Long, Void, Chat> {
        private ChatDao chatDao;

        private GetAsyncTask(ChatDao chatDao) {
            this.chatDao = chatDao;
        }

        @Override
        protected Chat doInBackground(Long... chatIds) {
            return chatDao.get(chatIds[0]);
        }
    }

    private static class UpdateAsyncTask extends AsyncTask<Chat, Void, Void> {
        private ChatDao chatDao;

        private UpdateAsyncTask(ChatDao chatDao) {
            this.chatDao = chatDao;
        }

        @Override
        protected Void doInBackground(Chat... chats) {
            chatDao.update(chats[0]);
            return null;
        }
    }

    private static class CreateAsyncTask extends AsyncTask<Chat, Void, Void> {
        private ChatDao chatDao;

        private CreateAsyncTask(ChatDao chatDao) {
            this.chatDao = chatDao;
        }

        @Override
        protected Void doInBackground(Chat... chats) {
            chatDao.create(chats[0]);
            return null;
        }
    }
}
