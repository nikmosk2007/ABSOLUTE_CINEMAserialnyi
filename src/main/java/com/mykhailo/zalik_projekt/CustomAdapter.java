package com.mykhailo.zalik_projekt;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class CustomAdapter extends RecyclerView.Adapter<CustomAdapter.MyViewHolder> {

    private final Context context;
    private final FragmentManager fragmentManager;
    private final ArrayList<String> cinema_id, cinema_title, cinema_author, cinema_episodes;

    public CustomAdapter(Context context, FragmentManager fragmentManager,
                         ArrayList<String> cinema_id,
                         ArrayList<String> cinema_title,
                         ArrayList<String> cinema_author,
                         ArrayList<String> cinema_episodes) {
        this.context = context;
        this.fragmentManager = fragmentManager;
        this.cinema_id = cinema_id;
        this.cinema_title = cinema_title;
        this.cinema_author = cinema_author;
        this.cinema_episodes = cinema_episodes;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.my_row, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        holder.cinema_id_txt.setText(String.valueOf(cinema_id.get(position)));
        holder.cinema_title_txt.setText(String.valueOf(cinema_title.get(position)));
        holder.cinema_author_txt.setText(String.valueOf(cinema_author.get(position)));
        holder.cinema_episodes_txt.setText(String.valueOf(cinema_episodes.get(position)));

        holder.mainLayout.setOnClickListener(view -> {
            int currentPosition = holder.getAdapterPosition();
            if (currentPosition != RecyclerView.NO_POSITION) {
                CinemaFormFragment editFragment = CinemaFormFragment.newInstanceForEdit(
                        String.valueOf(cinema_id.get(currentPosition)),
                        String.valueOf(cinema_title.get(currentPosition)),
                        String.valueOf(cinema_author.get(currentPosition)),
                        String.valueOf(cinema_episodes.get(currentPosition))
                );

                fragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, editFragment)
                        .addToBackStack(null)
                        .commit();
            }
        });
    }

    @Override
    public int getItemCount() {
        return cinema_id.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {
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