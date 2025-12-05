package com.example.HextreePOC;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Flag14 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flag14);
        Log.i("FLAG14", "REACHED ACTIVITY");
        Intent income = getIntent();
        Uri uri = income.getData();
        Log.i("FLAG14", uri.getQueryParameter("authChallenge"));
        String chall = uri.getQueryParameter("authChallenge");
        Uri solverURI = Uri.parse("hex://token?type=admin&authToken=598cc075e4379d027f61c02866917c6f1d992c67&authChallenge=".concat(chall));
        Log.i("URI", solverURI.toString());
        Intent flag14Solver = new Intent(Intent.ACTION_VIEW, solverURI);
        startActivity(flag14Solver);
    }
}