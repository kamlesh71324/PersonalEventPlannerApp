package com.example.personaleventplanner.adapter;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;

import com.example.personaleventplanner.R;
import com.example.personaleventplanner.model.Event;

import java.util.List;

public class EventAdapter extends RecyclerView.Adapter<EventAdapter.EventViewHolder> {

    private List<Event> eventList;

    public EventAdapter(List<Event> eventList) {
        this.eventList = eventList;
    }

    @NonNull
    @Override
    public EventViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_event, parent, false);

        return new EventViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EventViewHolder holder, int position) {

        Event event = eventList.get(position);

        holder.txtTitle.setText(event.getTitle());
        holder.txtCategory.setText(event.getCategory());
        holder.txtLocation.setText(event.getLocation());
        holder.txtDate.setText(event.getDateTime());

        holder.itemView.setOnClickListener(v -> {

            Bundle bundle = new Bundle();

            bundle.putInt("id", event.getId());
            bundle.putString("title", event.getTitle());
            bundle.putString("location", event.getLocation());
            bundle.putString("dateTime", event.getDateTime());

            Navigation.findNavController(v)
                    .navigate(R.id.editEventFragment, bundle);
        });
    }

    @Override
    public int getItemCount() {
        return eventList.size();
    }

    public static class EventViewHolder extends RecyclerView.ViewHolder {

        TextView txtTitle, txtCategory, txtLocation, txtDate;

        public EventViewHolder(@NonNull View itemView) {
            super(itemView);

            txtTitle = itemView.findViewById(R.id.txtTitle);
            txtCategory = itemView.findViewById(R.id.txtCategory);
            txtLocation = itemView.findViewById(R.id.txtLocation);
            txtDate = itemView.findViewById(R.id.txtDate);
        }
    }
}