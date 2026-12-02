package com.example.healthdsm24;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.preference.PreferenceManager;

public class HomePage extends AppCompatActivity {
    private Button Measurement;
    private Button Education;
    private Button About;
    private Button Logout;
    private TextView tvWelcomeUser;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.home_page), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvWelcomeUser = (TextView) findViewById(R.id.tvWelcomeUser);
        Measurement = (Button) findViewById(R.id.btMeasurement);
        Education = (Button) findViewById(R.id.btEducation);
        About = (Button) findViewById(R.id.btAbout);
        Logout = (Button) findViewById(R.id.btLogout);

        SharedPreferences mPreferences = PreferenceManager.getDefaultSharedPreferences(this);
        String userName = mPreferences.getString("key", "");
        if (!userName.isEmpty()) {
            tvWelcomeUser.setText("Welcome, " + userName);
        } else {
            tvWelcomeUser.setText("Welcome");
        }

        Measurement.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomePage.this, Measurement.class);
                startActivity(intent);
            }
        });

        Education.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomePage.this, Education.class);
                startActivity(intent);
            }
        });

        About.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomePage.this, About.class);
                startActivity(intent);
            }
        });

        Logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences mPreferences = PreferenceManager.getDefaultSharedPreferences(HomePage.this);
                SharedPreferences.Editor mEditor = mPreferences.edit();
                mEditor.remove("key");
                mEditor.apply();

                Toast.makeText(HomePage.this, "Logged out successfully", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(HomePage.this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });
    }
}
