package com.example.blooddonationapplication.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.example.blooddonationapplication.MainActivity;
import com.example.blooddonationapplication.R;
import com.google.firebase.auth.FirebaseAuth;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Récupération des boutons
        Button donBtn = findViewById(R.id.donBtn);
        Button patBtn = findViewById(R.id.patBtn);
        Button logoutBtn = findViewById(R.id.logoutBtn);

        // Gestion des clics
        donBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Naviguer vers DonationActivity
                Intent intent = new Intent(HomeActivity.this, DonationActivity.class);
                startActivity(intent);
            }
        });

        patBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Naviguer vers MainActivity
                Intent intent = new Intent(HomeActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });

        // Ajouter la logique pour déconnexion
        logoutBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Déconnexion de Firebase Auth
                FirebaseAuth.getInstance().signOut();

                // Affichage du Toast
                Toast.makeText(HomeActivity.this, "Logged out successfully", Toast.LENGTH_SHORT).show();

                // Naviguer vers LoginActivity après la déconnexion
                Intent intent = new Intent(HomeActivity.this, LoginActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish(); // Terminer l'activité HomeActivity
            }
        });
    }
}
