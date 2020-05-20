package com.example.hopr.ui.fragments;

import android.Manifest;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;

import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import com.bridgefy.sdk.client.Bridgefy;
import com.bridgefy.sdk.client.BridgefyClient;
import com.bridgefy.sdk.client.Config;
import com.bridgefy.sdk.client.Device;
import com.bridgefy.sdk.client.Message;
import com.bridgefy.sdk.client.MessageListener;
import com.bridgefy.sdk.client.RegistrationListener;
import com.bridgefy.sdk.client.Session;
import com.bridgefy.sdk.client.StateListener;
import com.bridgefy.sdk.framework.controller.BridgefyCore;
import com.example.hopr.R;
import com.example.hopr.ui.adapters.ChatAdapter;
import com.example.hopr.ui.contactsActivity;
import com.example.hopr.ui.entities.Chat;
import com.example.hopr.ui.entities.User;
import com.example.hopr.ui.mainActivity;
import com.example.hopr.ui.models.Peer;
import com.example.hopr.ui.repositories.ChatRepository;
import com.example.hopr.ui.repositories.UserRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;

import static android.os.ParcelFileDescriptor.MODE_APPEND;
import static com.bridgefy.sdk.client.BridgefyUtils.isThingsDevice;

public class TwoFragment extends Fragment{

    private static final String TAG = "TwoFragment";
    private RecyclerView chatList;
    private RecyclerView.Adapter chatAdapter;
    private RecyclerView.LayoutManager chatListLayoutManager;

    ArrayList<Chat> chats = new ArrayList<>();

    static final String PAYLOAD_DEVICE_TYPE = "device_type";
    static final String PAYLOAD_DEVICE_NAME = "device_name";
    static final String PAYLOAD_USER_NAME = "user_name";
    static final String PAYLOAD_PHONE = "phone";

    static final String INTENT_EXTRA_MSG = "message";
    static final String INTENT_EXTRA_NAME = "Device";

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
        contacts.setOnClickListener(view1 -> {
            startActivity(new Intent(getActivity(), contactsActivity.class));
        });
        //Bridgefy init
        Bridgefy.initialize(getActivity(), new RegistrationListener() {
            @Override
            public void onRegistrationSuccessful(BridgefyClient bridgefyClient) {
                Log.d(TAG, "onRegistrationSuccessful: " + "Bridgefy started!");
                startBridgefy();
            }

            @Override
            public void onRegistrationFailed(int errorCode, String message) {
                Log.d(TAG, "onRegistrationFailed: " + message);
            }
        });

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

    //Bridgefy methods
    private void startBridgefy() {
        Bridgefy.start(messageListener, stateListener);
    }

    //Message event's callbacks
    private MessageListener messageListener = new MessageListener() {
        @Override
        public void onMessageReceived(Message message) {
            // direct messages carrying a Device name represent device handshakes
            if (message.getContent().get(PAYLOAD_DEVICE_NAME) != null) {
                String phone = (String) message.getContent().get(PAYLOAD_PHONE);
                UserRepository userRepository = new UserRepository(getActivity().getApplication());
                try {
                    User peer = userRepository.getUser(phone);
                    peer.setUUID(message.getSenderId());
                    userRepository.update(peer);
                } catch (ExecutionException | InterruptedException e) {
                    e.printStackTrace();
                }
                Log.d(TAG, "Peer introduced itself: " + message.getContent().get(PAYLOAD_PHONE));

                // any other direct message should be treated as such
            } else {
                String incomingMessage = (String) message.getContent().get("text");
                Log.d(TAG, "Incoming private message: " + incomingMessage);
                //Broadcast Intent
                LocalBroadcastManager.getInstance(getActivity().getBaseContext()).sendBroadcast(
                        new Intent(message.getSenderId())
                                .putExtra(INTENT_EXTRA_MSG, incomingMessage));
            }
        }

        @Override
        public void onBroadcastMessageReceived(Message message) {
            // we should not expect to have connected previously to the device that originated
            // the incoming broadcast message, so device information is included in this packet
            String incomingMsg = (String) message.getContent().get("text");
            String deviceName  = (String) message.getContent().get(PAYLOAD_DEVICE_NAME);

            Log.d(TAG, "Incoming broadcast message: " + incomingMsg);
            //Broadcast Intent
            LocalBroadcastManager.getInstance(getActivity().getBaseContext()).sendBroadcast(
                    new Intent("BROADCAST")
                            .putExtra(INTENT_EXTRA_NAME, deviceName)
                            .putExtra(INTENT_EXTRA_MSG,  incomingMsg));
        }
    };

    //Bridgefy's connection callbacks
    StateListener stateListener = new StateListener() {
        @Override
        public void onDeviceConnected(final Device device, Session session) {
            Log.i(TAG, "onDeviceConnected: " + device.getUserId());

            SharedPreferences sharedPref = getActivity().getSharedPreferences("sharedPref", Context.MODE_PRIVATE);
            String myName = sharedPref.getString("NAME", "");
            String myPhone = sharedPref.getString("PHONE", "");

            // Handshaking
            HashMap<String, Object> map = new HashMap<>();
            map.put(PAYLOAD_DEVICE_NAME, Build.MANUFACTURER + " " + Build.MODEL);
            map.put(PAYLOAD_USER_NAME, myName);
            map.put(PAYLOAD_PHONE, myPhone);
            device.sendMessage(map);
        }

        @Override
        public void onDeviceLost(Device device) {
            Log.w(TAG, "onDeviceLost: " + device.getUserId());
            //peersAdapter.removePeer(device);
        }

        @Override
        public void onStartError(String message, int errorCode) {
            Log.e(TAG, "onStartError: " + message);

            if (errorCode == StateListener.INSUFFICIENT_PERMISSIONS) {
                ActivityCompat.requestPermissions(getActivity(),
                        new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 0);
            }
        }
    };
}
