package com.example.baitap01;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class BaiTap5Activity extends AppCompatActivity {

    private EditText etString;
    private Button btnReverseString;
    private TextView tvReversedString;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai_tap_5);

        etString = findViewById(R.id.et_string);
        btnReverseString = findViewById(R.id.btn_reverse_string);
        tvReversedString = findViewById(R.id.tv_reversed_string);

        btnReverseString.setOnClickListener(v -> {
            String input = etString.getText().toString();
            if (input.isEmpty()) {
                tvReversedString.setText("Kết quả:");
                return;
            }
            List<String> words = Arrays.asList(input.split("\\s+"));
            Collections.reverse(words);
            String reversedString = String.join(" ", words).toUpperCase();

            tvReversedString.setText("Kết quả: " + reversedString);
            Toast.makeText(BaiTap5Activity.this, reversedString, Toast.LENGTH_SHORT).show();
        });
    }
}