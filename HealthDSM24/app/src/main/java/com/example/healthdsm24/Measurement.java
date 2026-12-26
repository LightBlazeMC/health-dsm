package com.example.healthdsm24;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.preference.PreferenceManager;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Measurement extends AppCompatActivity {
    private EditText MeasurementET;
    private Button SendBT;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_measurement);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.measurement), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        MeasurementET = (EditText)findViewById(R.id.etMeasurement);
        SendBT = (Button)findViewById(R.id.btMeasubmit);

        SendBT.setOnClickListener(this::OnSend);
    }

    public void OnSend(View view) {
        String Measurement = MeasurementET.getText().toString().trim();
        if (Measurement.isEmpty()) {
            android.widget.Toast.makeText(this, "Please enter a measurement", android.widget.Toast.LENGTH_SHORT).show();
            return;
        }

        String type = "send";
        SharedPreferences mPreferences = PreferenceManager.getDefaultSharedPreferences(this);
        String savedId = mPreferences.getString("key", "");
        String id = savedId.isEmpty() ? "John" : savedId;

        Log.d("Measurement", "Sending data: id=" + id + ", measurement=" + Measurement);
        backgroundWorker BackgroundWorker = new backgroundWorker(this);
        BackgroundWorker.execute(type, id, Measurement);
    }
}