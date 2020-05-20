package com.example.hopr.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import com.bridgefy.sdk.client.BFEngineProfile;
import com.bridgefy.sdk.client.Bridgefy;
import com.example.hopr.R;
import com.example.hopr.ui.adapters.MessageAdapter;
import com.example.hopr.ui.entities.Chat;
import com.example.hopr.ui.models.Message;
import com.example.hopr.ui.repositories.ChatRepository;
import com.example.hopr.ui.repositories.UserRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;

public class chatActivity extends AppCompatActivity {

    private static final String TAG = "chatActivity";
    private RecyclerView messageList;
    private RecyclerView.Adapter messageAdapter;
    private RecyclerView.LayoutManager messageLayoutManager;

    ArrayList<Message> messages = new ArrayList<>();

    String chatId;
    long userId;
    String UUID;
    ChatRepository chatRepository;
    UserRepository userRepository;

    static final String INTENT_EXTRA_MSG = "message";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        chatId = getIntent().getExtras().getString("chatId");
        chatRepository = new ChatRepository(getApplication());
        userRepository = new UserRepository(getApplication());
        try {
            userId = chatRepository.getUserId(Long.parseLong(chatId));
            UUID = userRepository.getUUID(userId);
        } catch (ExecutionException | InterruptedException e) {
            e.printStackTrace();
        }


        Button send = findViewById(R.id.send);
        send.setOnClickListener(view -> sendMessage());

        // register the receiver to listen for incoming messages
        if (UUID != null) {
            LocalBroadcastManager.getInstance(getBaseContext())
                    .registerReceiver(new BroadcastReceiver() {
                        @Override
                        public void onReceive(Context context, Intent intent) {
                            Message messageObject = new Message(intent.getStringExtra(INTENT_EXTRA_MSG), 1);
                            try {
                                Chat chat = chatRepository.get(Long.parseLong(chatId));
                                //Add message to DB
                                chat.addMessage(messageObject);
                                chatRepository.update(chat);
                            } catch (ExecutionException | InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                    }, new IntentFilter(UUID));
        }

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
            try {
                Chat chat = chatRepository.get(Long.parseLong(chatId));
                //Add message to DB
                chat.addMessage(messageObject);
                chatRepository.update(chat);
            } catch (ExecutionException | InterruptedException e) {
                e.printStackTrace();
            }
            // create a HashMap object to send
            HashMap<String, Object> content = new HashMap<>();
            content.put("text", message.getText().toString());
            //Transmit message
            com.bridgefy.sdk.client.Message.Builder builder=new com.bridgefy.sdk.client.Message.Builder();
            builder.setContent(content).setReceiverId(UUID);
            Bridgefy.sendMessage(builder.build(), BFEngineProfile.BFConfigProfileLongReach);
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
