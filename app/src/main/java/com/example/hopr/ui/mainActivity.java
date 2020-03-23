package com.example.hopr.ui;
import android.Manifest;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.viewpager.widget.ViewPager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

import com.bridgefy.sdk.client.Bridgefy;
import com.bridgefy.sdk.client.BridgefyClient;
import com.bridgefy.sdk.client.Device;
import com.bridgefy.sdk.client.Message;
import com.bridgefy.sdk.client.RegistrationListener;
import com.bridgefy.sdk.client.MessageListener;
import com.bridgefy.sdk.client.Session;
import com.bridgefy.sdk.client.StateListener;
import com.bridgefy.sdk.logging.Log;
import com.example.hopr.ui.Fragments.OneFragment;
import com.example.hopr.ui.Fragments.TwoFragment;
import com.example.hopr.ui.Fragments.ThreeFragment;
import com.example.hopr.R;
import com.example.hopr.ui.entities.Peer;
import com.google.android.material.tabs.TabLayout;

public class mainActivity extends AppCompatActivity implements TabLayout.OnTabSelectedListener {
    private String TAG = "mainActivity";
    private Toolbar toolbar;
    private TabLayout tabLayout;
    private ViewPager viewPager;
    private int[] tabIcons = {
            R.drawable.bd_placeofinterest,
            R.drawable.bd_chat,
            R.drawable.bd_user
    };

    //Bridgefy objects..
    static final String PAYLOAD_DEVICE_NAME  = "device_name";
    static final String PAYLOAD_DEVICE_TYPE  = "device_type";
    static final String PAYLOAD_TEXT         = "text";
    static final String INTENT_EXTRA_NAME = "peerName";
    static final String INTENT_EXTRA_UUID = "peerUuid";
    static final String INTENT_EXTRA_TYPE = "deviceType";
    static final String INTENT_EXTRA_MSG  = "message";
    static final String BROADCAST_CHAT    = "Broadcast";

    private MessageListener messageListener = new MessageListener() {
        @Override
        public void onMessageReceived(Message message) {
            // Do something with the received message

            if (message.getContent().get(PAYLOAD_DEVICE_NAME) != null) {
                Peer peer = new Peer(message.getSenderId(),
                        (String) message.getContent().get(PAYLOAD_DEVICE_NAME));
                peer.setNearby(true);
                peer.setDeviceType(extractType(message));
                //peersAdapter.addPeer(peer);
                Log.d(TAG, "Peer introduced itself: " + peer.getDeviceName());

                // any other direct message should be treated as such
            } else {
                String incomingMessage = (String) message.getContent().get("text");
                Log.d(TAG, "Incoming private message: " + incomingMessage);
                LocalBroadcastManager.getInstance(getBaseContext()).sendBroadcast(
                        new Intent(message.getSenderId())
                                .putExtra(INTENT_EXTRA_MSG, incomingMessage));
            }
        }

        @Override
        public void onBroadcastMessageReceived(Message message) {
            // Public message sent to all nearby devices

            // we should not expect to have connected previously to the device that originated
            // the incoming broadcast message, so device information is included in this packet
            String incomingMsg = (String) message.getContent().get(PAYLOAD_TEXT);
            String deviceName  = (String) message.getContent().get(PAYLOAD_DEVICE_NAME);
            Peer.DeviceType deviceType = extractType(message);

            Log.d(TAG, "Incoming broadcast message: " + incomingMsg);
            LocalBroadcastManager.getInstance(getBaseContext()).sendBroadcast(
                    new Intent(BROADCAST_CHAT)
                            .putExtra(INTENT_EXTRA_NAME, deviceName)
                            .putExtra(INTENT_EXTRA_TYPE, deviceType)
                            .putExtra(INTENT_EXTRA_MSG,  incomingMsg));
        }
    };

    private Peer.DeviceType extractType(Message message) {
        int eventOrdinal;
        Object eventObj = message.getContent().get(PAYLOAD_DEVICE_TYPE);
        if (eventObj instanceof Double) {
            eventOrdinal = ((Double) eventObj).intValue();
        } else {
            eventOrdinal = (Integer) eventObj;
        }
        return Peer.DeviceType.values()[eventOrdinal];
    }

    private StateListener stateListener = new StateListener() {
        @Override
        public void onStartError(String message, int errorCode) {
            Log.e(TAG, "onStartError: " + message);

            if (errorCode == StateListener.INSUFFICIENT_PERMISSIONS) {
                ActivityCompat.requestPermissions(mainActivity.this,
                        new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 0);
            }
        }

        @Override
        public void onDeviceConnected(Device device, Session session) {
            // Do something with the found device
            Log.i(TAG, "onDeviceConnected: " + device.getUserId());
            // send our information to the Device
            HashMap<String, Object> map = new HashMap<>();
            map.put(PAYLOAD_DEVICE_NAME, Build.MANUFACTURER + " " + Build.MODEL);
            map.put(PAYLOAD_DEVICE_TYPE, Peer.DeviceType.ANDROID.ordinal());
            device.sendMessage(map);
        }

        @Override
        public void onDeviceLost(Device device) {
            // Let your implementation know that a device is no longer available
            Log.w(TAG, "onDeviceLost: " + device.getUserId());
            //peersAdapter.removePeer(device);
        }
    };
*/
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        toolbar = (Toolbar) findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
        }
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(false);
        getSupportActionBar().setTitle("Chat");
        viewPager = (ViewPager) findViewById(R.id.viewpager);
        setupViewPager(viewPager);
        tabLayout = (TabLayout) findViewById(R.id.tabs);
        tabLayout.setupWithViewPager(viewPager);
        tabLayout.setTabGravity(TabLayout.GRAVITY_FILL);
        tabLayout.addOnTabSelectedListener(this);
        setupTabIcons();

      //Bridgefy initialization
       /* Bridgefy.initialize(getApplicationContext(), new RegistrationListener() {
            @Override
            public void onRegistrationSuccessful(BridgefyClient bridgefyClient) {
                // Start Bridgefy
                Bridgefy.start(messageListener, stateListener);
            }

            @Override
            public void onRegistrationFailed(int errorCode, String message) {
                // Something went wrong: handle error code
                //Toast.makeText(getBaseContext(), getString(R.string.registration_error),
                        //Toast.LENGTH_LONG).show();
            }
        });
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle item selection
        switch (item.getItemId()) {
            case R.id.action_settings:
                Intent intent1 =new Intent(this,settingsActivity.class);//firstActivity
                startActivity(intent1);
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }
    private void setupTabIcons() {
        Objects.requireNonNull(tabLayout.getTabAt(0)).setIcon(tabIcons[0]);
        Objects.requireNonNull(tabLayout.getTabAt(1)).setIcon(tabIcons[1]);
        Objects.requireNonNull(tabLayout.getTabAt(2)).setIcon(tabIcons[2]);
        Objects.requireNonNull(Objects.requireNonNull(tabLayout.getTabAt(1)).getIcon()).setColorFilter(Color.WHITE, PorterDuff.Mode.SRC_IN);
        Objects.requireNonNull(Objects.requireNonNull(tabLayout.getTabAt(0)).getIcon()).setColorFilter(Color.parseColor("#a8a8a8"), PorterDuff.Mode.SRC_IN);
        Objects.requireNonNull(Objects.requireNonNull(tabLayout.getTabAt(2)).getIcon()).setColorFilter(Color.parseColor("#a8a8a8"), PorterDuff.Mode.SRC_IN);
    }

    private void setupViewPager(ViewPager viewPager) {
        ViewPagerAdapter adapter = new ViewPagerAdapter(getSupportFragmentManager());
        adapter.addFragment(new OneFragment(), "");
        adapter.addFragment(new TwoFragment(), "");
        adapter.addFragment(new ThreeFragment(), "");
        viewPager.setAdapter(adapter);
        viewPager.setCurrentItem(1);
    }

    @Override
    public void onTabSelected(TabLayout.Tab tab) {
        Objects.requireNonNull(tab.getIcon()).setColorFilter(Color.WHITE, PorterDuff.Mode.SRC_IN);
        switch (tab.getPosition()) {
            case 0:
                viewPager.setCurrentItem(0);
                toolbar.setTitle("Map");
                break;
            case 1:
                viewPager.setCurrentItem(1);
                toolbar.setTitle("Chat");
                break;
            case 2:
                viewPager.setCurrentItem(2);
                toolbar.setTitle("Aid");
                break;
        }
    }

    @Override
    public void onTabUnselected(TabLayout.Tab tab) {
        Objects.requireNonNull(tab.getIcon()).setColorFilter(Color.parseColor("#a8a8a8"), PorterDuff.Mode.SRC_IN);
    }
    @Override
    public void onTabReselected(TabLayout.Tab tab) {

    }

}

    class ViewPagerAdapter extends FragmentPagerAdapter {
        private final List<Fragment> mFragmentList = new ArrayList<>();
        private final List<String> mFragmentTitleList = new ArrayList<>();

        public ViewPagerAdapter(FragmentManager manager) {
            super(manager);
        }

        @Override
        public Fragment getItem(int position) {
            return mFragmentList.get(position);
        }

        @Override
        public int getCount() {
            return mFragmentList.size();
        }
        public void addFragment(Fragment fragment, String title) {
            mFragmentList.add(fragment);
            mFragmentTitleList.add(title);
        }
        @Override
        public CharSequence getPageTitle(int position) {
            return null;
        }
    }