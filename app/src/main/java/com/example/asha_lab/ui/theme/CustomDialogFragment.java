package com.example.asha_lab.ui.theme;

import android.os.Bundle;

import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;

import com.example.asha_lab.R;


public class CustomDialogFragment extends DialogFragment {
private View view;
private ImageView imgCancel;
private AppCompatButton btnOkay;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view= inflater.inflate(R.layout.fragment_custom_dialog, container, false);
        findViews();
        return view;
    }
    private void findViews(){
        imgCancel=view.findViewById(R.id.imgCancel);
        btnOkay=view.findViewById(R.id.btnOkay);
        imgCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
        btnOkay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getActivity(),"Okay button is clicked",Toast.LENGTH_SHORT).show();
                dismiss();
            }
        });

    }
}