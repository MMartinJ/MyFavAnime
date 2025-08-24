package com.practicafinal.MyFavAnime;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;


public class MainActivity extends AppCompatActivity {
    EditText etPelicula;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        etPelicula = findViewById(R.id.etPelicula);
        getSupportActionBar().setTitle(R.string.titleSearch);


    }

    public void BuscarClicked(View view) {
        if (etPelicula.getText().toString().trim().equalsIgnoreCase("")) {
            etPelicula.setError(getString(R.string.ErrMsgEmpty));
        }else {
            Intent intent = new Intent(this, MainActivity2.class);
            intent.putExtra("titulo", etPelicula.getText().toString());
            startActivity(intent);
        }
    }

    public void verlistaClicked(View view) {
        Intent intent = new Intent(this,ActivityFav.class);
        intent.putExtra("pelicula", "ver");
        startActivity(intent);
    }
}