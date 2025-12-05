package com.example.HextreePOC;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Flag11 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_flag11);

        TextView flag11Text = findViewById(R.id.flag11Text);
        Intent flag11Intent = getIntent();
        flag11Intent.putExtra("token", 1094795585);
        setResult(42, flag11Intent);
        finish();
    }
}