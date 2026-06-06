package com.example.electricitybillestimator;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;

public class MainActivity extends AppCompatActivity {
    DatabaseHelper myDb;
    Spinner spinnerMonth;
    EditText editUnits;
    SeekBar seekRebate;
    TextView tvRebateValue, tvTotalCharges, tvFinalCost;
    Button btnCalculate, btnSave, btnHistory, btnAbout;
    double calculatedTotal = 0.0, calculatedFinal = 0.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        myDb = new DatabaseHelper(this);
        spinnerMonth = findViewById(R.id.spinnerMonth);
        editUnits = findViewById(R.id.editUnits);
        seekRebate = findViewById(R.id.seekRebate);
        tvRebateValue = findViewById(R.id.tvRebateValue);
        tvTotalCharges = findViewById(R.id.tvTotalCharges);
        tvFinalCost = findViewById(R.id.tvFinalCost);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnSave = findViewById(R.id.btnSave);
        btnHistory = findViewById(R.id.btnHistory);
        btnAbout = findViewById(R.id.btnAbout);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, R.array.months_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerMonth.setAdapter(adapter);

        seekRebate.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) { tvRebateValue.setText(progress + "%"); }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        btnCalculate.setOnClickListener(v -> calculateBill());

        btnSave.setOnClickListener(v -> {
            if (calculatedFinal > 0) {
                boolean isInserted = myDb.insertData(spinnerMonth.getSelectedItem().toString(), Integer.parseInt(editUnits.getText().toString()), seekRebate.getProgress(), calculatedTotal, calculatedFinal);
                Toast.makeText(MainActivity.this, isInserted ? "Data Saved" : "Data Not Saved", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Please calculate first", Toast.LENGTH_SHORT).show();
            }
        });

        btnHistory.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, HistoryActivity.class)));
        btnAbout.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, AboutActivity.class)));
    }

    private void calculateBill() {
        String unitStr = editUnits.getText().toString();
        // Good Design Practice: Input validation and helpful notices
        if (unitStr.isEmpty()) { editUnits.setError("Please enter units"); return; }
        int units = Integer.parseInt(unitStr);
        if (units < 1 || units > 1000) { editUnits.setError("Units must be between 1 and 1000"); return; }

        calculatedTotal = 0.0;
        if (units <= 200) calculatedTotal = units * 0.218;
        else if (units <= 300) calculatedTotal = (200 * 0.218) + ((units - 200) * 0.334);
        else if (units <= 600) calculatedTotal = (200 * 0.218) + (100 * 0.334) + ((units - 300) * 0.516);
        else calculatedTotal = (200 * 0.218) + (100 * 0.334) + (300 * 0.516) + ((units - 600) * 0.546);

        double rebatePct = seekRebate.getProgress() / 100.0;
        calculatedFinal = calculatedTotal - (calculatedTotal * rebatePct);

        tvTotalCharges.setText(String.format("Total Charges: RM %.2f", calculatedTotal));
        tvFinalCost.setText(String.format("Final Cost: RM %.2f", calculatedFinal));
    }
}