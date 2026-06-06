package com.example.electricitybillestimator;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class HistoryActivity extends AppCompatActivity {

    DatabaseHelper myDb;
    ListView listView;
    ArrayList<String> listItem;
    ArrayList<String> listIds;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        // Initialize the database helper
        myDb = new DatabaseHelper(this);

        // Connect to the ListView in your XML
        listView = findViewById(R.id.listView);

        // Initialize the lists that will hold our data
        listItem = new ArrayList<>();
        listIds = new ArrayList<>();

        // (viewData() was removed from here and moved to onResume)

        // Listen for user clicks on any item in the list
        listView.setOnItemClickListener((parent, view, position, id) -> {
            // Create an Intent to open DetailActivity
            Intent intent = new Intent(HistoryActivity.this, DetailActivity.class);

            // Pass the specific Database ID of the clicked item to DetailActivity
            intent.putExtra("ID", listIds.get(position));

            // Start the new activity
            startActivity(intent);
        });
    }

    // --- NEW METHOD ADDED HERE ---
    // onResume automatically runs every time you return to this screen from DetailActivity
    @Override
    protected void onResume() {
        super.onResume();

        // Clear the old lists so we don't duplicate data
        listItem.clear();
        listIds.clear();

        // Fetch and display the fresh data
        viewData();
    }

    private void viewData() {
        // Request all data from the database
        Cursor cursor = myDb.getAllData();

        // If the database is empty, we MUST still set an empty adapter to clear the screen
        if (cursor.getCount() == 0) {
            ArrayAdapter<String> emptyAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listItem);
            listView.setAdapter(emptyAdapter);
            return;
        }

        // Loop through the results row by row
        while (cursor.moveToNext()) {
            // Store the ID (Column 0) in the hidden list
            listIds.add(cursor.getString(0));

            // Format the string to show only Month (Column 1) and Final Cost (Column 5)
            // String.format("%.2f") ensures the currency always has two decimal places
            String displayString = "Month: " + cursor.getString(1) +
                    " | Final Cost: RM " + String.format("%.2f", cursor.getDouble(5));

            // Add the formatted string to the visible list
            listItem.add(displayString);
        }

        // Create an adapter to bind the ArrayList to the ListView
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listItem);

        // Set the adapter to the ListView to display the items on screen
        listView.setAdapter(adapter);
    }
}