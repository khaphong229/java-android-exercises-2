package com.example.maytinhmini;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText numberOne, numberTwo;
    Button btnAdd, btnSub, btnMul, btnDiv;
    TextView result;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        numberOne = findViewById(R.id.numberOne);
        numberTwo = findViewById(R.id.numberTwo);
        btnAdd = findViewById(R.id.btnAdd);
        btnSub = findViewById(R.id.btnSub);
        btnDiv = findViewById(R.id.btnDiv);
        btnMul = findViewById(R.id.btnMul);
        result = findViewById(R.id.result);

        btnAdd.setOnClickListener(v -> cal('+'));
        btnSub.setOnClickListener(v -> cal('-'));
        btnMul.setOnClickListener(v -> cal('*'));
        btnDiv.setOnClickListener(v -> cal('/'));

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void cal(char method){
        String a1 = numberOne.getText().toString().trim();
        String a2 = numberTwo.getText().toString().trim();
        int ans = 0;

            int num1 = Integer.parseInt(a1);
            int num2 = Integer.parseInt(a2);

            switch (method){
                case '+':
                    ans = num1 + num2;
                    break;
                case '-':
                    ans = num1 - num2;
                    break;
                case '*':
                    ans = num1 * num2;
                    break;
                case '/':
                    if (num2 == 0) {
                        Toast.makeText(this, "Khong the chi cho 0", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    ans = num1 / num2;
                    break;
            }
            result.setText("Ket qua la: " + ans);

    }
}