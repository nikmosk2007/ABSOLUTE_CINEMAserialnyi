package com.mykhailo.zalik_projekt;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class CustomAdapter extends RecyclerView.Adapter<CustomAdapter.MyViewHolder> {

    private Context context;
    Activity activity;
    private ArrayList cinema_id, cinema_title, cinema_author, cinema_episodes;

    CustomAdapter (Activity activity, Context context, ArrayList cinema_id,
                   ArrayList cinema_title,
                   ArrayList cinema_author,
                   ArrayList cinema_episodes){
        this.activity = activity;
        this.context = context;
        this.cinema_id = cinema_id;
        this.cinema_title = cinema_title;
        this.cinema_author = cinema_author;
        this.cinema_episodes = cinema_episodes;
    }

    @NonNull
    @Override
    public CustomAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.my_row, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CustomAdapter.MyViewHolder holder, @SuppressLint("RecyclerView") final int position) {
        holder.cinema_id_txt.setText(String.valueOf(cinema_id.get(position)));
        holder.cinema_title_txt.setText(String.valueOf(cinema_title.get(position)));
        holder.cinema_author_txt.setText(String.valueOf(cinema_author.get(position)));
        holder.cinema_episodes_txt.setText(String.valueOf(cinema_episodes.get(position)));
        holder.mainLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(context, UpdateActivity.class);
                intent.putExtra("id", String.valueOf(cinema_id.get(position)));
                intent.putExtra("title", String.valueOf(cinema_title.get(position)));
                intent.putExtra("author", String.valueOf(cinema_author.get(position)));
                intent.putExtra("episodes", String.valueOf(cinema_episodes.get(position)));
                activity.startActivityForResult(intent, 1);
            }
        });
    }

    @Override
    public int getItemCount() {
        return cinema_id.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {

        TextView cinema_id_txt, cinema_title_txt, cinema_author_txt, cinema_episodes_txt;
        LinearLayout mainLayout;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            cinema_id_txt = itemView.findViewById(R.id.cinema_id_txt);
            cinema_title_txt = itemView.findViewById(R.id.cinema_title_txt);
            cinema_author_txt = itemView.findViewById(R.id.cinema_author_txt);
            cinema_episodes_txt = itemView.findViewById(R.id.cinema_episodes_txt);
            mainLayout = itemView.findViewById(R.id.mainLayout);
        }
    }
}
