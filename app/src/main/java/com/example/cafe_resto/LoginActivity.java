package com.example.cafe_resto;


import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    private static final String PREF_NAME = "student_helper_prefs";
    private static final String KEY_USER_NAME = "user_name";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText etUserName = findViewById(R.id.etUserName);
        Button btnContinue = findViewById(R.id.btnContinue);

        SharedPreferences sharedPreferences = getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String savedName = sharedPreferences.getString(KEY_USER_NAME, "");
        if (!savedName.isEmpty()) {
            etUserName.setText(savedName);
        }

        btnContinue.setOnClickListener(v -> {
            String name = etUserName.getText().toString().trim();
            if (name.isEmpty()) {
                Toast.makeText(LoginActivity.this, "Entrez votre prenom.", Toast.LENGTH_SHORT).show();
                return;
            }

            sharedPreferences.edit().putString(KEY_USER_NAME, name).apply();
            Toast.makeText(LoginActivity.this, "Bienvenue " + name + " !", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(LoginActivity.this, MainActivity.class);
            intent.putExtra("nom",name) ;
            startActivity(intent);
            finish();
        });
    }
}
