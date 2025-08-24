package com.practicafinal.MyFavAnime;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;

public class ActivityFav extends AppCompatActivity implements PeliAdapter.OnItemClickListener {
    ArrayList<Peli> peliculas;
    Peli pelicula;


    RecyclerView recyclerView;
    RecyclerView.LayoutManager layoutManager;
    PeliAdapter adapter;
    SharedPreferences sp;
    AlertDialog.Builder builder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fav);

        getSupportActionBar().setTitle(getString(R.string.titleFav));
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        sp = getSharedPreferences("MyUserPrefs",MODE_PRIVATE);

        builder = new AlertDialog.Builder(this);

        loadData();

        if(peliculas == null){
            peliculas = new ArrayList<>();
        }
        try {
            pelicula = (Peli) getIntent().getSerializableExtra("pelicula");
            peliculas.add(pelicula);
        }
        catch (Exception e) {

        }


        saveData();

        recyclerView = findViewById(R.id.pelisList);
        layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);

        adapter = new PeliAdapter(peliculas,this);

        adapter.setClickListener(this);
        recyclerView.setAdapter(adapter);
        adapter.notifyDataSetChanged();


    }
    private void saveData(){

        SharedPreferences.Editor editor = sp.edit();
        Gson gson = new Gson();
        String json = gson.toJson(peliculas);
        editor.putString("peliList",json);
        editor.commit();
    }
    private void loadData(){

        SharedPreferences sp = getApplicationContext().getSharedPreferences("MyUserPrefs", Context.MODE_PRIVATE);
        Gson gson = new Gson();
        String json = sp.getString("peliList","");
        Type type = new TypeToken<ArrayList<Peli>>() {}.getType();
        peliculas = gson.fromJson(json, type);

    }
    @Override
    public void onClick(View view, int position) {

        Intent intent = new Intent(this,ActivityDetail.class);

        Peli peli = peliculas.get(position);
        intent.putExtra("peli", peli);

        try{
            startActivity(intent);
        }
        catch (ActivityNotFoundException e){
            Toast.makeText(this,"error",Toast.LENGTH_LONG).show();
        }

    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu2, menu);
        return true;
    }
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
            case R.id.actionClear:
                builder.setMessage(R.string.dialog_message) .setTitle(R.string.dialog_title);
                builder.setMessage(R.string.dialog_message)
                        .setCancelable(false)
                        .setPositiveButton(R.string.dialogYes, new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int id) {

                                SharedPreferences preferences = getSharedPreferences("MyUserPrefs", Context.MODE_PRIVATE);
                                SharedPreferences.Editor editor = preferences.edit();
                                editor.clear();
                                editor.commit();
                                peliculas.clear();
                                adapter.notifyDataSetChanged();
                                Toast.makeText(getApplicationContext(),R.string.dialogDeleted,
                                        Toast.LENGTH_SHORT).show();
                            }
                        })
                        .setNegativeButton(R.string.dialogNo, new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int id) {
                                dialog.cancel();

                            }
                        });
                AlertDialog alert = builder.create();

                alert.show();



                break;

            case R.id.actionShare:
                String json = new Gson().toJson(peliculas);
                Intent intent = new Intent(Intent.ACTION_SEND);
                intent.setType("text/plain");
                intent.putExtra(Intent.EXTRA_TEXT,
                        json);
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