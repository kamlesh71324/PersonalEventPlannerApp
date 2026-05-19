package com.example.personaleventplanner.fragment;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.example.personaleventplanner.R;
import com.example.personaleventplanner.database.EventDatabase;
import com.example.personaleventplanner.model.Event;

public class EditEventFragment extends Fragment {

    private EditText editTitle, editLocation, editDateTime;
    private Button btnUpdate, btnDelete, btnBack;
    private EventDatabase database;
    private Event currentEvent;

    public EditEventFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_edit_event, container, false);

        editTitle = view.findViewById(R.id.editTitle);
        editLocation = view.findViewById(R.id.editLocation);
        editDateTime = view.findViewById(R.id.editDateTime);

        btnUpdate = view.findViewById(R.id.btnUpdate);
        btnDelete = view.findViewById(R.id.btnDelete);
        btnBack = view.findViewById(R.id.btnBack);

        database = EventDatabase.getInstance(requireContext());

        Bundle bundle = getArguments();

        if (bundle != null) {
            int id = bundle.getInt("id");
            String title = bundle.getString("title");
            String location = bundle.getString("location");
            String dateTime = bundle.getString("dateTime");

            currentEvent = new Event(title, "Work", location, dateTime);
            currentEvent.setId(id);

            editTitle.setText(title);
            editLocation.setText(location);
            editDateTime.setText(dateTime);
        }

        btnUpdate.setOnClickListener(v -> updateEvent(v));
        btnDelete.setOnClickListener(v -> showDeleteConfirmation(v));
        btnBack.setOnClickListener(v ->
                Navigation.findNavController(v).navigate(R.id.eventListFragment)
        );

        return view;
    }

    private void updateEvent(View view) {
        String title = editTitle.getText().toString().trim();
        String location = editLocation.getText().toString().trim();
        String dateTime = editDateTime.getText().toString().trim();

        if (TextUtils.isEmpty(title) || TextUtils.isEmpty(dateTime)) {
            Toast.makeText(requireContext(), "Title and Date are required", Toast.LENGTH_SHORT).show();
            return;
        }

        currentEvent.setTitle(title);
        currentEvent.setLocation(location);
        currentEvent.setDateTime(dateTime);

        database.eventDao().update(currentEvent);

        Toast.makeText(requireContext(), "Event updated successfully", Toast.LENGTH_SHORT).show();

        Navigation.findNavController(view).navigate(R.id.eventListFragment);
    }

    private void showDeleteConfirmation(View view) {
        new AlertDialog.Builder(requireContext())
                .setTitle("Delete Event")
                .setMessage("Are you sure you want to delete this event?")
                .setPositiveButton("Delete", (dialog, which) -> deleteEvent(view))
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void deleteEvent(View view) {
        database.eventDao().delete(currentEvent);

        Toast.makeText(requireContext(), "Event deleted successfully", Toast.LENGTH_SHORT).show();

        Navigation.findNavController(view).navigate(R.id.eventListFragment);
    }
}
