package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;

import com.example.myapplication.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    private int currentFragment = 1;

    private String name;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());

        setContentView(binding.getRoot());

        // Fragment1 بالبداية
        Fragment1 fragment1 = Fragment1.newInstance(null, null);

        getSupportFragmentManager()
                .beginTransaction()
                .add(R.id.fragment_container, fragment1)
                .commit();

        binding.buttonContinue.setOnClickListener(view -> {

            // الانتقال من Fragment1 الى Fragment2
            if (currentFragment == 1) {

                if (!TextUtils.isEmpty(
                        Fragment1.fragment1Binding.editText.getText().toString())) {

                    name = Fragment1.fragment1Binding.editText.getText().toString();

                    Fragment2 fragment2 = Fragment2.newInstance(name);

                    getSupportFragmentManager()
                            .beginTransaction()
                            .replace(R.id.fragment_container, fragment2)
                            .addToBackStack(null)
                            .commit();

                    currentFragment = 2;

                } else {

                    Toast.makeText(
                            getApplicationContext(),
                            "Enter name!",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }

            // الانتقال من Fragment2 الى Fragment3
            else if (currentFragment == 2) {

                Fragment3 fragment3 = Fragment3.newInstance(name);

                getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, fragment3)
                        .addToBackStack(null)
                        .commit();

                currentFragment = 3;

                // اخفاء زر الActivity
                binding.buttonContinue.setVisibility(View.GONE);
            }
        });
    }
}