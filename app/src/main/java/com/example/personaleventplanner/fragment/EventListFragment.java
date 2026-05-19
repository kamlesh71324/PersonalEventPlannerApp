package com.example.personaleventplanner.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.personaleventplanner.R;
import com.example.personaleventplanner.adapter.EventAdapter;
import com.example.personaleventplanner.database.EventDatabase;
import com.example.personaleventplanner.model.Event;

import java.util.List;

public class EventListFragment extends Fragment {

    private RecyclerView recyclerView;
    private LinearLayout emptyLayout;
    private EventDatabase database;

    public EventListFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_event_list, container, false);

        recyclerView = view.findViewById(R.id.recyclerEvents);
        emptyLayout = view.findViewById(R.id.emptyLayout);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        database = EventDatabase.getInstance(requireContext());

        List<Event> events = database.eventDao().getAllEvents();

        if (events.isEmpty()) {
            recyclerView.setVisibility(View.GONE);
            emptyLayout.setVisibility(View.VISIBLE);
        } else {
            recyclerView.setVisibility(View.VISIBLE);
            emptyLayout.setVisibility(View.GONE);

            EventAdapter adapter = new EventAdapter(events);
            recyclerView.setAdapter(adapter);
        }

        return view;
    }
}
