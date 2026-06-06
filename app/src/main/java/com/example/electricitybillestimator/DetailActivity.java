package com.example.electricitybillestimator;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    DatabaseHelper myDb;
    TextView tvMonth, tvUnits, tvRebate, tvTotal, tvFinal;
    Button btnDelete;
    String selectedId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // Initialize the database helper
        myDb = new DatabaseHelper(this);

        // Link the Java variables to the XML layout elements
        tvMonth = findViewById(R.id.tvDetMonth);
        tvUnits = findViewById(R.id.tvDetUnits);
        tvRebate = findViewById(R.id.tvDetRebate);
        tvTotal = findViewById(R.id.tvDetTotal);
        tvFinal = findViewById(R.id.tvDetFinal);
        btnDelete = findViewById(R.id.btnDelete);

        // Retrieve the specific database ID passed from HistoryActivity
        selectedId = getIntent().getStringExtra("ID");

        // Load the data for this specific ID
        loadData();

        // Set up the Delete button
        btnDelete.setOnClickListener(v -> {
            // Delete the row from the database
            if (myDb.deleteData(selectedId) > 0) {
                // Show a success message
                Toast.makeText(DetailActivity.this, "Data Deleted", Toast.LENGTH_SHORT).show();
                // Close this activity and return to the previous screen
                finish();
            }
        });
    }

    private void loadData() {
        // Query the database for the row matching the selectedId
        Cursor cursor = myDb.getDataById(selectedId);

        // Move the cursor to the first (and only) result
        if (cursor.moveToFirst()) {
            // Populate the TextViews with the data from the database columns
            tvMonth.setText("Month: " + cursor.getString(1));
            tvUnits.setText("Units (kWh): " + cursor.getString(2));
            tvRebate.setText("Rebate: " + cursor.getString(3) + "%");

            // Format currency fields to always show 2 decimal places
            tvTotal.setText("Total Charges: RM " + String.format("%.2f", cursor.getDouble(4)));
            tvFinal.setText("Final Cost: RM " + String.format("%.2f", cursor.getDouble(5)));
        }

        // Close the cursor to free up memory
        cursor.close();
    }
}