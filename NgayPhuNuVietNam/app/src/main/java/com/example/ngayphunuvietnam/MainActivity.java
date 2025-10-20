package com.example.ngayphunuvietnam;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button guiLoiChuc, xemThiep;
    ConstraintLayout mainLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        guiLoiChuc = findViewById(R.id.guiLoiChuc);
        xemThiep = findViewById(R.id.xemThiep);
        mainLayout = findViewById(R.id.main);

        guiLoiChuc.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, GreetingActivity.class);
            startActivity(intent);
        });

        xemThiep.setOnClickListener( view -> {
            startActivity(new Intent(MainActivity.this, CardActivity.class));
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}