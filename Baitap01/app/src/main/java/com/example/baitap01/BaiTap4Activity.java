package com.example.baitap01;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class BaiTap4Activity extends AppCompatActivity {

    private EditText etNumbers;
    private Button btnProcessNumbers;
    private TextView tvEvenNumbers;
    private TextView tvOddNumbers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai_tap_4);

        etNumbers = findViewById(R.id.et_numbers);
        btnProcessNumbers = findViewById(R.id.btn_process_numbers);
        tvEvenNumbers = findViewById(R.id.tv_even_numbers);
        tvOddNumbers = findViewById(R.id.tv_odd_numbers);

        btnProcessNumbers.setOnClickListener(v -> {
            String inputText = etNumbers.getText().toString();
            if (inputText.isEmpty()) {
                tvEvenNumbers.setText("Số chẵn: ");
                tvOddNumbers.setText("Số lẻ: ");
                return;
            }
            String[] numbersStr = inputText.split(",");
            ArrayList<Integer> numbers = new ArrayList<>();
            for (String s : numbersStr) {
                try {
                    numbers.add(Integer.parseInt(s.trim()));
                } catch (NumberFormatException e) {
                    // Ignore non-integer inputs
                }
            }

            ArrayList<Integer> evenNumbers = new ArrayList<>();
            ArrayList<Integer> oddNumbers = new ArrayList<>();

            for (int number : numbers) {
                if (number % 2 == 0) {
                    evenNumbers.add(number);
                } else {
                    oddNumbers.add(number);
                }
            }

            String evenResult = evenNumbers.stream()
                                           .map(String::valueOf)
                                           .collect(Collectors.joining(", "));
            String oddResult = oddNumbers.stream()
                                         .map(String::valueOf)
                                         .collect(Collectors.joining(", "));

            tvEvenNumbers.setText("Số chẵn: " + evenResult);
            tvOddNumbers.setText("Số lẻ: " + oddResult);

            Log.d("BaiTap4", "Even numbers: " + evenNumbers.toString());
            Log.d("BaiTap4", "Odd numbers: " + oddNumbers.toString());
        });
    }
}