package com.example.projetws;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    Button btnGo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Si tu as un bouton dans activity_main.xml
        btnGo = findViewById(R.id.btnGo);
        btnGo.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, AddEtudiant.class);
            startActivity(i);
        });
    }
}