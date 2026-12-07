package com.example.asha_lab.ui.theme;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import com.example.asha_lab.R;


public class ProfileFragment extends Fragment {
    private Button btnEditProfile;
    private View view;
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment


                view =inflater.inflate(R.layout.fragment_profile, container, false);
    findViews();
                return view;
    }
    private void findViews(){
        btnEditProfile=view.findViewById(R.id.btnEditProfile);
        btnEditProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(getActivity(),DashboardActivity.class);
                startActivity(intent);
            }
        });
    }
}