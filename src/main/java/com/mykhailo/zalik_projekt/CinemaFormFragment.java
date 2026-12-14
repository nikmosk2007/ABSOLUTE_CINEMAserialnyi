package com.mykhailo.zalik_projekt;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

public class CinemaFormFragment extends Fragment {

    private static final String ARG_ID = "id";
    private static final String ARG_TITLE = "title";
    private static final String ARG_AUTHOR = "author";
    private static final String ARG_EPISODES = "episodes";

    private EditText title_input, author_input, episodes_input;
    private Button save_button, delete_button;

    private String id, title, author, episodes;
    private boolean isEditMode = false;

    public static CinemaFormFragment newInstanceForAdd() {
        return new CinemaFormFragment();
    }

    public static CinemaFormFragment newInstanceForEdit(String id, String title, String author, String episodes) {
        CinemaFormFragment fragment = new CinemaFormFragment();
        Bundle args = new Bundle();
        args.putString(ARG_ID, id);
        args.putString(ARG_TITLE, title);
        args.putString(ARG_AUTHOR, author);
        args.putString(ARG_EPISODES, episodes);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null && getArguments().containsKey(ARG_ID)) {
            isEditMode = true;
            id = getArguments().getString(ARG_ID);
            title = getArguments().getString(ARG_TITLE);
            author = getArguments().getString(ARG_AUTHOR);
            episodes = getArguments().getString(ARG_EPISODES);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_cinema_form, container, false);

        title_input = view.findViewById(R.id.title_input2);
        author_input = view.findViewById(R.id.author_input2);
        episodes_input = view.findViewById(R.id.watched_episodes2);
        save_button = view.findViewById(R.id.update_button);
        delete_button = view.findViewById(R.id.delete_button);

        if (isEditMode) {
            title_input.setText(title);
            author_input.setText(author);
            episodes_input.setText(episodes);
            save_button.setText("Оновити");
            delete_button.setVisibility(View.VISIBLE);
        } else {
            save_button.setText("Додати");
            delete_button.setVisibility(View.GONE);
        }

        save_button.setOnClickListener(v -> {
            String newTitle = title_input.getText().toString().trim();
            String newAuthor = author_input.getText().toString().trim();
            String newEpisodes = episodes_input.getText().toString().trim();

            if (newTitle.isEmpty() || newAuthor.isEmpty() || newEpisodes.isEmpty()) {
                Toast.makeText(requireContext(), "Заповніть усі поля", Toast.LENGTH_SHORT).show();
                return;
            }

            MyDatabaseHelper myDB = new MyDatabaseHelper(requireContext());
            if (isEditMode) {
                myDB.updateData(id, newTitle, newAuthor, newEpisodes);
            } else {
                myDB.addCinema(newTitle, newAuthor, Integer.parseInt(newEpisodes));
            }
            getParentFragmentManager().popBackStack();
        });

        delete_button.setOnClickListener(v -> confirmDialog());

        return view;
    }

    private void confirmDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle("Видалити " + title + " ?");
        builder.setMessage("Ви впевнені, що хочете видалити " + title + " ?");
        builder.setPositiveButton("Так", (dialogInterface, i) -> {
            MyDatabaseHelper myDB = new MyDatabaseHelper(requireContext());
            myDB.deleteOneRow(id);
            getParentFragmentManager().popBackStack();
        });
        builder.setNegativeButton("Ні", (dialogInterface, i) -> {});
        builder.create().show();
    }
}