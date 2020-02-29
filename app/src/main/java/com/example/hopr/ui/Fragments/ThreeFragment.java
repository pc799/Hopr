package com.example.hopr.ui.Fragments;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import com.example.hopr.R;
import com.example.hopr.ui.pbActivity;
import com.example.hopr.ui.rescueActivity;
import com.example.hopr.ui.resourceActivity;
import com.example.hopr.ui.weatherActivity;

public class ThreeFragment extends Fragment {
    Button weatherButton, rescueButton, resourceButton, pbButton;

    public ThreeFragment() {
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }
    public void openweatherActivity() {
        Intent weather = new Intent(getActivity(), weatherActivity.class);
        startActivity(weather);
    }

    public void openrescueActivity() {
        Intent rescue = new Intent(getActivity(), rescueActivity.class);
        startActivity(rescue);
    }

    public void openresourceActivity() {
        Intent resource = new Intent(getActivity(), resourceActivity.class);
        startActivity(resource);
    }

    public void openpbActivity() {
        Intent pb = new Intent(getActivity(), pbActivity.class);
        startActivity(pb);
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        weatherButton = getActivity().findViewById(R.id.weatherButton);
        /*weatherButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openweatherActivity();
            }
        });
        rescueButton = rescueButton.findViewById(R.id.rescueButton);
        rescueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openrescueActivity();
            }
        });
        resourceButton = resourceButton.findViewById(R.id.resourceButton);
        resourceButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openresourceActivity();
            }
        });
        pbButton = pbButton.findViewById(R.id.pbButton);
        pbButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openpbActivity();
            }
        });*/
        return inflater.inflate(R.layout.fragment_three, container, false);
    }
}