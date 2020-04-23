package com.example.hopr.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import com.example.hopr.R;
import com.example.hopr.ui.adapters.MessageAdapter;
import com.example.hopr.ui.entities.Chat;
import com.example.hopr.ui.models.Message;
import com.example.hopr.ui.repositories.ChatRepository;

import java.util.ArrayList;
import java.util.concurrent.ExecutionException;

public class chatActivity extends AppCompatActivity {

    private static final String TAG = "chatActivity";
    private RecyclerView messageList;
    private RecyclerView.Adapter messageAdapter;
    private RecyclerView.LayoutManager messageLayoutManager;

    ArrayList<Message> messages = new ArrayList<>();

    String chatId;
    ChatRepository chatRepository;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        chatId = getIntent().getExtras().getString("chatId");
        chatRepository = new ChatRepository(getApplication());

        Button send = findViewById(R.id.send);
        send.setOnClickListener(view -> sendMessage());

        initializeRecyclerView();
        getChatMessages();
    }

    private void getChatMessages() {
        try {
            Chat chat = chatRepository.get(Long.parseLong(chatId));
            //messages = chat.getMessages();
            //messageLayoutManager.scrollToPosition(messages.size()-1);
            chatRepository.getLiveChat(Long.parseLong(chatId)).observe(this, messageObserver -> {
                messages.clear();
                for (Message i : messageObserver.getMessages()) {
                    messages.add(i);
                    Log.d("MESSAGE ADAPTER", "MessageAdapter: " + i.getText());
                    messageAdapter.notifyDataSetChanged();
                }
            });

            //messageAdapter.notifyDataSetChanged();
        } catch (ExecutionException | InterruptedException e) {
            e.printStackTrace();
        }

    }

    private void sendMessage() {
        EditText message = findViewById(R.id.TypeMessage);
        if (!message.getText().toString().isEmpty()) {
            Message messageObject = new Message(message.getText().toString(), 0);
            Log.d(TAG, "sendMessage: " + messageObject.getText());
            try {
                Chat chat = chatRepository.get(Long.parseLong(chatId));
                //Add message to DB
                chat.addMessage(messageObject);
                chatRepository.update(chat);
            } catch (ExecutionException | InterruptedException e) {
                e.printStackTrace();
            }
        }
        message.setText(null);
    }

    private void initializeRecyclerView() {
        messageList = findViewById(R.id.messageList);
        messageList.setNestedScrollingEnabled(false); //Disable scrolling
        messageList.setHasFixedSize(false); //He prefers it
        messageLayoutManager = new LinearLayoutManager(getApplicationContext(), RecyclerView.VERTICAL, false);
        messageList.setLayoutManager(messageLayoutManager);
        messageAdapter = new MessageAdapter(messages);
        messageList.setAdapter(messageAdapter);
    }
}
