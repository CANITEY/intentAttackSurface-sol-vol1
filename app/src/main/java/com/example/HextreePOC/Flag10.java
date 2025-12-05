package com.example.HextreePOC;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Flag10 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_flag10);
        TextView flag10Flag = findViewById(R.id.flag10Flag);
        Intent flag10Sol = getIntent();
        String flag = flag10Sol.getStringExtra("flag");
        flag10Flag.setText(flag);
        Log.i("FLAG10", flag);
        Toast sol = Toast.makeText(Flag10.this, flag, Toast.LENGTH_LONG);
        sol.show();
    }
}