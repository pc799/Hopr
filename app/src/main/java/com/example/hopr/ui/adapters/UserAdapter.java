package com.example.hopr.ui.adapters;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.hopr.R;
import com.example.hopr.ui.entities.Chat;
import com.example.hopr.ui.entities.User;
import com.example.hopr.ui.repositories.ChatRepository;

import java.util.ArrayList;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserListViewHolder> {

    ArrayList<User> users;

    //constructor
    public UserAdapter(ArrayList<User> users) {
        this.users = users;
    }

    @NonNull
    @Override
    public UserListViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View layoutView = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_user, null, false);
        RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutView.setLayoutParams(layoutParams);

        return new UserListViewHolder(layoutView);
    }

    @Override
    public void onBindViewHolder(@NonNull UserListViewHolder userListViewHolder, int i) {
        userListViewHolder.name.setText(users.get(i).getName());
        userListViewHolder.phone.setText(users.get(i).getPhone());

        userListViewHolder.listLayout.setOnClickListener(view -> {
            //set chat key
            ChatRepository chatRepository = new ChatRepository((Application) view.getContext().getApplicationContext());
            //Log.d("USER ADAPTER", "onBindViewHolder: " + users.get(i).getId());
            Chat chat = new Chat(users.get(i).getId());
            chatRepository.create(chat);
        });
    }

    @Override
    public int getItemCount() {
        return users.size();
    }

    public class UserListViewHolder extends RecyclerView.ViewHolder {
        public TextView name, phone;
        public LinearLayout listLayout;
        public UserListViewHolder(View view) {
            super(view);
            name = view.findViewById(R.id.name);
            phone = view.findViewById(R.id.phone);
            listLayout = view.findViewById(R.id.listLayout);
        }
    }
}
