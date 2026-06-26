package com.example.myapplication;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;

import com.example.myapplication.databinding.Fragment3Binding;

public class Fragment3 extends Fragment {

    Fragment3Binding binding;

    String userName;

    public Fragment3() {

    }

    public static Fragment3 newInstance(String name) {

        Fragment3 fragment = new Fragment3();

        Bundle bundle = new Bundle();

        bundle.putString("username", name);

        fragment.setArguments(bundle);

        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (getArguments() != null) {

            userName = getArguments().getString("username");
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = Fragment3Binding.inflate(inflater, container, false);

        // عرض الاسم
        binding.textViewName.setText(userName);

        // checkbox
        binding.checkBox.setOnCheckedChangeListener(
                (buttonView, isChecked) -> {

                    if (isChecked) {

                        binding.buttonFinish.setEnabled(true);

                        binding.buttonFinish.setText("Finish");

                    } else {

                        binding.buttonFinish.setEnabled(false);

                        binding.buttonFinish.setText("Continue");
                    }
                });

        return binding.getRoot();
    }
}