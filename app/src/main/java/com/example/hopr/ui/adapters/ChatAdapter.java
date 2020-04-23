package com.example.hopr.ui.adapters;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hopr.R;
import com.example.hopr.ui.chatActivity;
import com.example.hopr.ui.entities.Chat;

import java.util.ArrayList;

public class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.ChatListViewHolder> {
    ArrayList<Chat> chats;

    //constructor
    public ChatAdapter(ArrayList<Chat> chats) {
        this.chats = chats;
    }

    @NonNull
    @Override
    public ChatAdapter.ChatListViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View layoutView = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_chat, null, false);
        RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutView.setLayoutParams(layoutParams);

        return new ChatListViewHolder(layoutView);
    }

    @Override
    public void onBindViewHolder(@NonNull final ChatAdapter.ChatListViewHolder ChatListViewHolder, int i) {
        ChatListViewHolder.title.setText(String.valueOf(chats.get(i).getId()));
        ChatListViewHolder.listLayout.setOnClickListener(view -> {
            //Call chat activity
            Intent intent = new Intent(view.getContext(), chatActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("chatId", String.valueOf(chats.get(ChatListViewHolder.getAdapterPosition()).getId()));
            intent.putExtras(bundle);
            view.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return chats.size();
    }

    class ChatListViewHolder extends RecyclerView.ViewHolder {
        TextView title;
        LinearLayout listLayout;
        ChatListViewHolder(View view) {
            super(view);
            title = view.findViewById(R.id.title);
            listLayout = view.findViewById(R.id.ChatListLayout);
        }
    }
}
