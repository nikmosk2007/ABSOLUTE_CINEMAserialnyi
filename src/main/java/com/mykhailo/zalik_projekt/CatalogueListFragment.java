package com.mykhailo.zalik_projekt;

import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.view.MenuHost;
import androidx.core.view.MenuProvider;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class CatalogueListFragment extends Fragment {

    private RecyclerView recyclerView;
    private FloatingActionButton add_button;
    private ImageView empty_imageview;
    private TextView no_data;

    private MyDatabaseHelper myDB;
    private ArrayList<String> cinema_id, cinema_title, cinema_author, cinema_episodes;
    private CustomAdapter customAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_catalogue_list, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        add_button = view.findViewById(R.id.add_button);
        empty_imageview = view.findViewById(R.id.empty_imageView);
        no_data = view.findViewById(R.id.no_data);

        add_button.setOnClickListener(v -> {
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, CinemaFormFragment.newInstanceForAdd())
                    .addToBackStack(null)
                    .commit();
        });

        myDB = new MyDatabaseHelper(requireContext());
        cinema_id = new ArrayList<>();
        cinema_title = new ArrayList<>();
        cinema_author = new ArrayList<>();
        cinema_episodes = new ArrayList<>();

        customAdapter = new CustomAdapter(requireContext(), getParentFragmentManager(),
                cinema_id, cinema_title, cinema_author, cinema_episodes);
        recyclerView.setAdapter(customAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        setupMenu();
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        storeDataInArrays();
    }

    private void storeDataInArrays() {
        cinema_id.clear();
        cinema_title.clear();
        cinema_author.clear();
        cinema_episodes.clear();

        Cursor cursor = myDB.readAllData();
        if (cursor != null) {
            if (cursor.getCount() == 0) {
                empty_imageview.setVisibility(View.VISIBLE);
                no_data.setVisibility(View.VISIBLE);
            } else {
                while (cursor.moveToNext()) {
                    cinema_id.add(cursor.getString(0));
                    cinema_title.add(cursor.getString(1));
                    cinema_author.add(cursor.getString(2));
                    cinema_episodes.add(cursor.getString(3));
                }
                empty_imageview.setVisibility(View.GONE);
                no_data.setVisibility(View.GONE);
            }
            cursor.close();
        }
        customAdapter.notifyDataSetChanged();
    }

    private void setupMenu() {
        MenuHost menuHost = requireActivity();
        menuHost.addMenuProvider(new MenuProvider() {
            @Override
            public void onCreateMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
                menuInflater.inflate(R.menu.my_menu, menu);
            }

            @Override
            public boolean onMenuItemSelected(@NonNull MenuItem item) {
                if (item.getItemId() == R.id.delete_all) {
                    confirmDialog();
                    return true;
                }
                return false;
            }
        }, getViewLifecycleOwner(), Lifecycle.State.RESUMED);
    }

    private void confirmDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle("Видалити все?");
        builder.setMessage("Ви впевнені, що хочете видалити все?");
        builder.setPositiveButton("Так", (dialogInterface, i) -> {
            myDB.deleteAllData();
            storeDataInArrays(); // Одразу оновлюємо список без перезапуску Activity
        });
        builder.setNegativeButton("Ні", (dialogInterface, i) -> {});
        builder.create().show();
    }
}