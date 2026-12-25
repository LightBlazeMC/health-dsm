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
    }

    public void OnSend(View view) {

        String Measurement = MeasurementET.getText().toString();
        String type = "send";
        // String type = "receive";
        SharedPreferences mPreferences = PreferenceManager.getDefaultSharedPreferences(this);
        SharedPreferences.Editor editor = mPreferences.edit();
        String id = mPreferences.getString("key", "");

        //Log.e("OnSend", "inside of OnSend" + type + id + Measurement);
        backgroundWorker BackgroundWorker = new backgroundWorker(this);
        BackgroundWorker.execute(type, id, Measurement);
    }

}