package com.practicafinal.MyFavAnime;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

public class ActivityError extends AppCompatActivity {
    TextView tvError;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_error);
        getSupportActionBar().setTitle("ERROR");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            tvError = findViewById(R.id.tvError);
            String error = getIntent().getStringExtra("error");
            tvError.setText(error);
    }
    @Override
    public boolean onSupportNavigateUp() {
        finish(); //Tanca aquesta activity.
        return true;
    }
}