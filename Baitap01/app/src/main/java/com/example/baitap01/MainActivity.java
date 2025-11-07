package com.example.baitap01;

import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_main);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnBaiTap4 = findViewById(R.id.btn_bai_tap_4);
        Button btnBaiTap5 = findViewById(R.id.btn_bai_tap_5);

        btnBaiTap4.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, BaiTap4Activity.class);
            startActivity(intent);
        });

        btnBaiTap5.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, BaiTap5Activity.class);
            startActivity(intent);
        });
    }
}