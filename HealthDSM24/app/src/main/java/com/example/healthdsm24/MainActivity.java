package com.example.healthdsm24;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.preference.PreferenceManager;

public class MainActivity extends AppCompatActivity {
    private SharedPreferences mPreferences;
    private SharedPreferences.Editor mEditor;

    private EditText User;
    private EditText Pass;
    private Button Login;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
                super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        User = (EditText) findViewById(R.id.editUser);
        Pass = (EditText) findViewById(R.id.editPass);
        Login = (Button) findViewById(R.id.buttonLogin);

        Login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validate(User.getText().toString(), Pass.getText().toString());
            }
        });
    }

    private void validate(String userName, String userPass) {
        //Log.e("validate", "before if" + userName);
        //Log.e("validate", "before if" + userPass);
        if ((userName.equals("John")) && (userPass.equals("1234"))) {
            mPreferences = PreferenceManager.getDefaultSharedPreferences(this);
            mEditor = mPreferences.edit();
            mEditor.putString("key", userName);
            mEditor.commit();
            String id = mPreferences.getString("key", "");
            //Log.e("validate", "id of sharedpref " + id);

            Toast.makeText(MainActivity.this, "Login Successful", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(MainActivity.this, HomePage.class);
            startActivity(intent);
            //Log.e("validate", "inside if");
        } else {
            Toast.makeText(MainActivity.this, "Incorrect username or password", Toast.LENGTH_SHORT).show();
        }
    }
}
