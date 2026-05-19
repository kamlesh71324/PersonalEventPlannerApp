# Personal Event Planner App

## Overview
The Personal Event Planner App is an Android application developed using Android Studio and Java. The purpose of the application is to help users organise and manage personal events such as appointments, trips, work schedules, and social activities.

The application allows users to create, view, update, and delete events using a modern Android user interface. The app also stores data locally using Room Database so that events remain saved even after the application is closed or restarted.

---

# Features

## CRUD Operations
- Create new events
- View all upcoming events
- Update existing events
- Delete unwanted events

## Event Information
Each event contains:
- Title
- Category
- Location
- Date and Time

## Validation and Error Handling
- Prevents empty title field
- Prevents empty date field
- Prevents selecting past dates
- Toast messages for successful actions and errors
- Delete confirmation dialog

## Navigation
- Bottom Navigation Bar
- Jetpack Navigation Component
- Fragments used instead of multiple Activities

## Data Persistence
- Room Database implementation
- Local data storage
- Events remain saved after restarting the app

## Additional UI Improvements
- Improved event cards
- Empty state screen
- Better layouts and spacing
- Modern Material Design styling

---

# Technologies Used

- Java
- Android Studio
- Room Database
- RecyclerView
- Fragments
- Jetpack Navigation Component
- Material Design Components

---

# Main Project Files

| File | Purpose |
|------|----------|
| Event.java | Stores event data |
| EventDao.java | Database operations |
| EventDatabase.java | Creates Room Database |
| AddEventFragment.java | Handles adding events |
| EventListFragment.java | Displays all events |
| EditEventFragment.java | Handles updating and deleting |
| nav_graph.xml | Navigation management |

---

# Testing

The application was tested for:
- CRUD functionality
- Validation and error handling
- Navigation between screens
- Data persistence after restarting the app
- Edit and delete functionality
- Empty state handling

---

# Author

Kamlesh

---

# GitHub Repository

https://github.com/kamlesh71324/PersonalEventPlannerApp
