package com.practicafinal.MyFavAnime;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.TextView;

import com.squareup.picasso.Picasso;

public class ActivityDetail extends AppCompatActivity {
    TextView tvTitulo;
    TextView tvSynopsis;
    ImageView imageView;
    Peli pelicula;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        getSupportActionBar().setTitle(getString(R.string.titleDetail));
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);


        tvTitulo = findViewById(R.id.tvTitulo);
        tvSynopsis = findViewById(R.id.tvSynopsis);
        imageView = findViewById(R.id.image_url);


        pelicula = (Peli) getIntent().getSerializableExtra("peli");

        tvTitulo.setText(pelicula.getTitle());
        tvSynopsis.setText(pelicula.getSynopsis());

        Picasso.get().load(pelicula.getImage_url()).into(imageView);

    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu, menu);
        return true;
    }
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
            case R.id.actionFav:

                Intent intent = new Intent(this,ActivityFav.class);
                intent.putExtra("pelicula", pelicula);
                startActivity(intent);
                break;

        }
        return (super.onOptionsItemSelected(item));
    }
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}