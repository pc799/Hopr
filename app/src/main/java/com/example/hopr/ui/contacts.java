package com.example.hopr.ui;

import android.database.Cursor;
import android.os.Bundle;

import com.example.hopr.R;
import com.example.hopr.ui.adapter.UserAdapter;
import com.example.hopr.ui.entities.User;

import android.provider.ContactsContract;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.widget.LinearLayout;

import java.util.ArrayList;

public class contacts extends AppCompatActivity {

    private RecyclerView userList;
    private RecyclerView.Adapter userAdapter;
    private RecyclerView.LayoutManager userListLayoutManager;

    ArrayList<User> users = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contacts);

        initializeRecyclerView();
        getContactList();
    }

    private void getContactList() {
        Cursor phones = getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, null, null, null);
        while (phones.moveToNext()) {
            String name = phones.getString(phones.getColumnIndex(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME));
            String phone = phones.getString(phones.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER));

            User user = new User(name, phone);
            users.add(user);
            userAdapter.notifyDataSetChanged();
        }
    }

    private void initializeRecyclerView() {
        userList = findViewById(R.id.userList);
        userList.setNestedScrollingEnabled(false); //Disable scrolling
        userList.setHasFixedSize(false); //He prefers it
        userListLayoutManager = new LinearLayoutManager(getApplicationContext(), LinearLayout.VERTICAL, false);
        userList.setLayoutManager(userListLayoutManager);
        userAdapter = new UserAdapter(users);
        userList.setAdapter(userAdapter);

    }

}
