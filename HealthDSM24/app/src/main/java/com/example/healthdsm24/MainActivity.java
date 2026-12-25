package com.example.healthdsm24;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.preference.PreferenceManager;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class MainActivity extends AppCompatActivity {
    // Hashed credentials (SHA-256) to avoid storing plaintext in code
    private static final String STORED_USER_HASH = "a8cfcd74832004951b4408cdb0a5dbcd8c7e52d43f7fe244bf720582e05241da"; // SHA-256 for "John"
    private static final String STORED_PASS_HASH = "03ac674216f3e15c761ee1a5e255f067953623c8b388b4459e13f978d7c846f4"; // SHA-256 for "1234"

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
        String hashedUser = hashString(userName);
        String hashedPass = hashString(userPass);

        if (STORED_USER_HASH.equalsIgnoreCase(hashedUser) && STORED_PASS_HASH.equalsIgnoreCase(hashedPass)) {
            mPreferences = PreferenceManager.getDefaultSharedPreferences(this);
            mEditor = mPreferences.edit();
            mEditor.putString("key", userName);
            mEditor.commit();

            Toast.makeText(MainActivity.this, "Login Successful", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(MainActivity.this, HomePage.class);
            startActivity(intent);
        } else {
            Toast.makeText(MainActivity.this, "Incorrect username or password", Toast.LENGTH_SHORT).show();
        }
    }

    private String hashString(String input) {
        if (input == null) {
            return "";
        }
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            Log.e("MainActivity", "Error hashing input", e);
            return "";
        }
    }
}

