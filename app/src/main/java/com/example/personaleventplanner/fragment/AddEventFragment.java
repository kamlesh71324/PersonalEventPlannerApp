package com.example.personaleventplanner.fragment;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.personaleventplanner.R;
import com.example.personaleventplanner.database.EventDatabase;
import com.example.personaleventplanner.model.Event;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class AddEventFragment extends Fragment {

    private EditText editTitle, editLocation, editDateTime;
    private Spinner spinnerCategory;
    private Button btnSave;
    private EventDatabase database;
    private Calendar selectedCalendar;

    public AddEventFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_add_event, container, false);

        editTitle = view.findViewById(R.id.editTitle);
        editLocation = view.findViewById(R.id.editLocation);
        editDateTime = view.findViewById(R.id.editDateTime);
        spinnerCategory = view.findViewById(R.id.spinnerCategory);
        btnSave = view.findViewById(R.id.btnSave);

        database = EventDatabase.getInstance(requireContext());
        selectedCalendar = Calendar.getInstance();

        String[] categories = {"Work", "Social", "Travel", "Appointment", "Other"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_dropdown_item,
                categories
        );
        spinnerCategory.setAdapter(adapter);

        editDateTime.setOnClickListener(v -> showDateTimePicker());

        btnSave.setOnClickListener(v -> saveEvent());

        return view;
    }

    private void showDateTimePicker() {
        Calendar now = Calendar.getInstance();

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                requireContext(),
                (datePicker, year, month, day) -> {
                    selectedCalendar.set(Calendar.YEAR, year);
                    selectedCalendar.set(Calendar.MONTH, month);
                    selectedCalendar.set(Calendar.DAY_OF_MONTH, day);

                    TimePickerDialog timePickerDialog = new TimePickerDialog(
                            requireContext(),
                            (timePicker, hour, minute) -> {
                                selectedCalendar.set(Calendar.HOUR_OF_DAY, hour);
                                selectedCalendar.set(Calendar.MINUTE, minute);

                                SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
                                editDateTime.setText(format.format(selectedCalendar.getTime()));
                            },
                            now.get(Calendar.HOUR_OF_DAY),
                            now.get(Calendar.MINUTE),
                            true
                    );

                    timePickerDialog.show();
                },
                now.get(Calendar.YEAR),
                now.get(Calendar.MONTH),
                now.get(Calendar.DAY_OF_MONTH)
        );

        datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis());
        datePickerDialog.show();
    }

    private void saveEvent() {
        String title = editTitle.getText().toString().trim();
        String category = spinnerCategory.getSelectedItem().toString();
        String location = editLocation.getText().toString().trim();
        String dateTime = editDateTime.getText().toString().trim();

        if (title.isEmpty()) {
            Toast.makeText(requireContext(), "Please enter event title", Toast.LENGTH_SHORT).show();
            return;
        }

        if (dateTime.isEmpty()) {
            Toast.makeText(requireContext(), "Please select date and time", Toast.LENGTH_SHORT).show();
            return;
        }

        if (selectedCalendar.before(Calendar.getInstance())) {
            Toast.makeText(requireContext(), "Past date/time is not allowed", Toast.LENGTH_SHORT).show();
            return;
        }

        Event event = new Event(title, category, location, dateTime);
        database.eventDao().insert(event);

        Toast.makeText(requireContext(), "Event saved successfully", Toast.LENGTH_SHORT).show();

        editTitle.setText("");
        editLocation.setText("");
        editDateTime.setText("");
        spinnerCategory.setSelection(0);
    }
}
