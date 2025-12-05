package com.example.HextreePOC;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Flag22 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_flag22);
        TextView flag22View = findViewById(R.id.flag22Text);
        Intent flagIntent = getIntent();
        String flagStr = flagIntent.getStringExtra("flag");
        Log.i("FLAG22", "IWASHERE");
        Log.i("FLAG22", flagStr);
        flag22View.setText(flagStr);
        Toast.makeText(Flag22.this, flagStr, Toast.LENGTH_LONG).show();
    }
}