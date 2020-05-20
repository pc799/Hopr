package com.example.hopr.ui;

import android.database.Cursor;
import android.os.Bundle;

import com.example.hopr.R;
import com.example.hopr.ui.adapters.UserAdapter;
import com.example.hopr.ui.entities.User;
import com.example.hopr.ui.repositories.UserRepository;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;
import com.google.i18n.phonenumbers.PhoneNumberUtil;

import android.provider.ContactsContract;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.telephony.TelephonyManager;
import android.util.Log;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class contactsActivity extends AppCompatActivity {

    private static final String TAG = "contactsActivity";
    private RecyclerView userList;
    private RecyclerView.Adapter userAdapter;
    private RecyclerView.LayoutManager userListLayoutManager;

    ArrayList<User> users = new ArrayList<>();
    ArrayList<User> contactList = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contacts);

        initializeRecyclerView();
        getContactList();
    }

    private void getContactList() {
        String ISOPrefix = getCountryISO();
        Cursor phones = getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, null, null, null);
        while (phones.moveToNext()) {
            String name = phones.getString(phones.getColumnIndex(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME));
            String phone = phones.getString(phones.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER));

            //Flatten phone number
            phone = phone.replace(" ", "");
            phone = phone.replace("-", "");
            phone = phone.replace("(", "");
            phone = phone.replace(")", "");
            if(!String.valueOf(phone.charAt(0)).equals("+"))
                phone = ISOPrefix + phone;

            User user = new User(name, phone);
            contactList.add(user);
            getUserDetails(user);
        }
    }

    private void getUserDetails(User user) {
        UserRepository userRepository = new UserRepository(getApplication());
        DatabaseReference userDB = FirebaseDatabase.getInstance().getReference().child("user");
        Query query = userDB.orderByChild("phone").equalTo(user.getPhone());
        query.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                if(dataSnapshot.exists()) {
                    String phone = "", name = "";
                    for(DataSnapshot childSnapshot: dataSnapshot.getChildren()) {
                        if(childSnapshot.child("phone").getValue() != null)
                            phone = childSnapshot.child("phone").getValue().toString();
                        if(childSnapshot.child("name").getValue() != null)
                            name = childSnapshot.child("name").getValue().toString();
                        
                        User contact = new User(name, phone);
                        //if (name.equals(phone)) {
                            for (User iterator : contactList) {
                                if (iterator.getPhone().equals(contact.getPhone())) {
                                    contact.setName(iterator.getName());
                                }
                            }
                        //}

                        try {
                            if(userRepository.find(phone) == 0) {
                                long id =  userRepository.insert(contact);
                                contact.setId(id);
                            }
                            else {
                                long id = userRepository.getId(phone);
                                contact.setId(id);
                            }
                            } catch (ExecutionException | InterruptedException e) {
                            e.printStackTrace();
                        }
                        boolean contains = false;
                        for (User i : users) {
                            if (i.getId() == contact.getId()) {
                                contains = true;
                                break;
                            }
                        }
                        if (!contains)
                            users.add(contact);
                        userAdapter.notifyDataSetChanged();
                        return;
                    }
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {

            }
        });
    }

    private String getCountryISO() {
        String iso = null;
        TelephonyManager telephonyManager = (TelephonyManager) getApplicationContext().getSystemService(getApplicationContext().TELEPHONY_SERVICE);
        if(telephonyManager.getNetworkCountryIso() != null)
            if(!telephonyManager.getNetworkCountryIso().equals(""))
                iso = telephonyManager.getNetworkCountryIso().toUpperCase();
        return "+" + PhoneNumberUtil.getInstance().getCountryCodeForRegion(iso);
    }

    private void initializeRecyclerView() {
        userList = findViewById(R.id.userList);
        userList.setNestedScrollingEnabled(false); //Disable scrolling
        userList.setHasFixedSize(false); //He prefers it
        userListLayoutManager = new LinearLayoutManager(getApplicationContext(), RecyclerView.VERTICAL, false);
        userList.setLayoutManager(userListLayoutManager);
        userAdapter = new UserAdapter(users);
        userList.setAdapter(userAdapter);

    }

}
