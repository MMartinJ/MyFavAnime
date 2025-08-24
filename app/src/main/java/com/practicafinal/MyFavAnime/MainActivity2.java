package com.practicafinal.MyFavAnime;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.android.volley.NetworkError;
import com.android.volley.ParseError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.ServerError;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;

public class MainActivity2 extends AppCompatActivity implements PeliAdapter.OnItemClickListener{

    RequestQueue queue;

    RecyclerView recyclerView;
    RecyclerView.LayoutManager layoutManager;
    PeliAdapter adapter;
    ArrayList<Peli> peliculas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        getSupportActionBar().setTitle(getString(R.string.titleResult));
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        queue = Volley.newRequestQueue(getApplicationContext());

        String titulo = getIntent().getStringExtra("titulo");


        URL url = null;
        try {
            url = new URL("https://api.jikan.moe/v4/anime?q=" + URLEncoder.encode(titulo, "UTF-8" ) );
        } catch (Exception e) {
            e.printStackTrace();
        }

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET, url.toString(), null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            String res = "";

                            JSONArray pelis = response.getJSONArray("data");

                            Intent intentError = new Intent(getBaseContext(),ActivityError.class);
                            if(pelis.length() == 0){
                                finish();
                                intentError.putExtra("error",getString(R.string.ErrMsg500));
                                startActivity(intentError);
                            }

                            for (int i = 0; i < pelis.length(); i++) {

                                String type = pelis.getJSONObject(i).getString("type");
                                int episodes = Integer.parseInt(pelis.getJSONObject(i).getString("episodes"));
                                String score = pelis.getJSONObject(i).getString("score");
                                String title = pelis.getJSONObject(i).getString("title");
                                String synopsis = pelis.getJSONObject(i).getString("synopsis");
                                String image = pelis.getJSONObject(i).getJSONObject("images").getJSONObject("jpg").getString("image_url");

                                float scorefloat = 0;
                                if(score != "null"){
                                    scorefloat = Float.parseFloat(score);
                                }
                                Peli peli = new Peli(image,
                                        title,
                                        "airing",
                                        type,
                                        episodes,
                                        scorefloat,
                                        synopsis);


                                /*
                                Peli peli = new Peli(pelis.getJSONObject(i).getString("image_url"),
                                        pelis.getJSONObject(i).getString("title"),
                                        pelis.getJSONObject(i).getString("airing"),
                                        pelis.getJSONObject(i).getString("type"),
                                        Integer.parseInt(pelis.getJSONObject(i).getString("episodes")),
                                        Float.parseFloat(pelis.getJSONObject(i).getString("score")),
                                        pelis.getJSONObject(i).getString("synopsis"));*/


                                peliculas.add(peli);
                                adapter.notifyDataSetChanged();
                            }



                        } catch (Exception e) {

                            e.printStackTrace();

                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {


                Intent intentError = new Intent(getBaseContext(),ActivityError.class);

                if( error instanceof NetworkError) {

                    intentError.putExtra("error",getString(R.string.ErrMsgConection));
                } else if( error instanceof ServerError) {

                    finish();
                    intentError.putExtra("error",getString(R.string.ErrMsg500));
                } else if( error instanceof ParseError) {

                    intentError.putExtra("error",getString(R.string.ErrMsgParse));
                } else if( error instanceof TimeoutError) {

                    intentError.putExtra("error",getString(R.string.ErrMsgTimeout));
                }
                startActivity(intentError);
            }


        });
        queue.add(jsonObjectRequest);

        recyclerView = findViewById(R.id.pelisList);

        layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);

        peliculas = new ArrayList<>();
        adapter = new PeliAdapter(peliculas,this);
        adapter.setClickListener(this);
        recyclerView.setAdapter(adapter);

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
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }


}