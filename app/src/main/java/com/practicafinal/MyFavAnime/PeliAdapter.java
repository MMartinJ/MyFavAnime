package com.practicafinal.MyFavAnime;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class PeliAdapter extends RecyclerView.Adapter<PeliAdapter.ViewHolder> {

    ArrayList<Peli> data;
    Context context;
    OnItemClickListener listener;

    public void setClickListener(OnItemClickListener itemClickListener) {
        this.listener = itemClickListener;
    }

    public interface OnItemClickListener {
        public void onClick(View view, int position);
    }

    public PeliAdapter(ArrayList<Peli> data, Context context) {
        this.data = data;
        this.context = context;
    }

    @NonNull
    @Override
    public PeliAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.row, parent, false);
        ViewHolder vh = new ViewHolder(v,listener);
        return vh;
    }

    @Override
    public void onBindViewHolder(@NonNull PeliAdapter.ViewHolder holder, int position) {
        Peli pelicula = data.get(position);

        Picasso.get().load(pelicula.getImage_url()).into(holder.image_url);
        holder.title.setText(pelicula.getTitle());
        if(Boolean.getBoolean(pelicula.getAiring())){
            holder.airing.setText(context.getString((R.string.tvAiring)));
        }
        else{
            holder.airing.setText(context.getString(R.string.tvNotAiring));
        }
        holder.type.setText(context.getString(R.string.tvMedia) + pelicula.getType());
        holder.episodes.setText(context.getString(R.string.tvEpisodes) + pelicula.getEpisodes().toString());
        holder.score.setText(context.getString(R.string.tvScore) + pelicula.getScore().toString());

    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener{

        TextView title;
        TextView airing;
        TextView type;
        TextView episodes;
        TextView score;
        ImageView image_url;


        OnItemClickListener onItemClickListener;

        public ViewHolder(@NonNull View itemView,OnItemClickListener onItemClickListener) {
            super(itemView);
            this.onItemClickListener = onItemClickListener;
            title = itemView.findViewById(R.id.tvTitle);
            airing = itemView.findViewById(R.id.tvAiring);
            type = itemView.findViewById(R.id.tvType);
            episodes = itemView.findViewById(R.id.tvEpisodes);
            score = itemView.findViewById(R.id.tvScore);
            image_url = itemView.findViewById(R.id.imageView);

            itemView.setOnClickListener(this);

        }
        @Override
        public void onClick(View view) {
            onItemClickListener.onClick(view, getAdapterPosition());
        }
    }


}
