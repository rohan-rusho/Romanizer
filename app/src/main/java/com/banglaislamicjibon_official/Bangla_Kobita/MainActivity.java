package com.banglaislamicjibon_official.Bangla_Kobita;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;

public class MainActivity extends AppCompatActivity {

    private AppCompatEditText inputNumber;
    private TextView textResult;
    private AppCompatButton btnConvert, btnShare, btnCopy;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputNumber = findViewById(R.id.inputNumber);
        textResult = findViewById(R.id.textResult);
        btnConvert = findViewById(R.id.btnConvert);
        btnShare = findViewById(R.id.btnShare);
        btnCopy = findViewById(R.id.btnCopy);

        btnConvert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String numberStr = inputNumber.getText().toString().trim();
                if (TextUtils.isEmpty(numberStr)) {
                    Toast.makeText(MainActivity.this, "Please enter a number", Toast.LENGTH_SHORT).show();
                    return;
                }
                try {
                    int number = Integer.parseInt(numberStr);
                    if (number <= 0 || number > 3999) {
                        textResult.setText("Enter a number between 1 and 3999");
                        return;
                    }
                    String roman = toRoman(number);
                    textResult.setText("Roman Numeral: " + roman);
                } catch (NumberFormatException e) {
                    textResult.setText("Invalid number");
                }
                btnShare.setVisibility(View.VISIBLE);
                btnCopy.setVisibility(View.VISIBLE);
            }
        });

        // Add share/copy logic if needed
    }

    // Converts integer to Roman numeral
    private String toRoman(int num) {
        String[] romans = {"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
        int[] values   = {1000,900,500,400,100,90,50,40,10,9,5,4,1};
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < values.length; i++) {
            while (num >= values[i]) {
                num -= values[i];
                sb.append(romans[i]);
            }
        }
        return sb.toString();
    }
}