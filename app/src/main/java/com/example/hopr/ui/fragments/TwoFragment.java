package com.example.hopr.ui.fragments;

import android.Manifest;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import com.example.hopr.R;
import com.example.hopr.ui.adapters.ChatAdapter;
import com.example.hopr.ui.entities.Chat;
import com.example.hopr.ui.repositories.ChatRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class TwoFragment extends Fragment{

    private static final String TAG = "TwoFragment";
    private RecyclerView chatList;
    private RecyclerView.Adapter chatAdapter;
    private RecyclerView.LayoutManager chatListLayoutManager;

    ArrayList<Chat> chats = new ArrayList<>();

    public TwoFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_two, container, false);

        Button contacts = view.findViewById(R.id.contacts);
        contacts.setOnClickListener(view1 -> startActivity(new Intent(getActivity(), com.example.hopr.ui.contacts.class)));

        getPermission();
        initializeRecyclerView(view);
        getChatList();

        return view;
    }

    private void getPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            requestPermissions(new String[]{Manifest.permission.WRITE_CONTACTS, Manifest.permission.READ_CONTACTS}, 1);
        }
    }

    private void getChatList() {
        ChatRepository chatRepository = new ChatRepository(getActivity().getApplication());
        chatRepository.display().observe(getViewLifecycleOwner(), chatObserver -> {
            for (Chat i : chatObserver) {
                boolean present = false;
                for (Chat j : chats) {
                    if (i.getUserId() == j.getUserId()) {
                        present = true;
                        break;
                    }
                }
                if (!present) {
                    chats.add(i);
                    chatAdapter.notifyDataSetChanged();
                }
            }
        });
    }

    private void initializeRecyclerView(View view) {
        chatList = view.findViewById(R.id.chatList);
        chatList.setNestedScrollingEnabled(false); //Disable scrolling
        chatList.setHasFixedSize(false); //He prefers it
        chatListLayoutManager = new LinearLayoutManager(getActivity(), RecyclerView.VERTICAL, false);
        chatList.setLayoutManager(chatListLayoutManager);
        chatAdapter = new ChatAdapter(chats);
        chatList.setAdapter(chatAdapter);
    }
}
