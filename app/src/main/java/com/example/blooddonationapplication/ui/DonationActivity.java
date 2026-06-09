package com.example.blooddonationapplication.ui;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.blooddonationapplication.DatabaseHelper;
import com.example.blooddonationapplication.R;
import com.example.blooddonationapplication.adapter.DonationAdapter;
import com.example.blooddonationapplication.model.DonationModel;

import java.util.ArrayList;
import java.util.List;

public class DonationActivity extends AppCompatActivity {

    private ListView donationListView;
    private EditText searchEditText;
    private DatabaseHelper dbHelper;
    private List<DonationModel> donationList;
    private List<DonationModel> filteredDonationList;
    private DonationAdapter donationAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donations);

        // Initialiser la base de données et la ListView
        dbHelper = new DatabaseHelper(this);
        donationListView = findViewById(R.id.donationListView);
        searchEditText = findViewById(R.id.search);

        // Récupérer toutes les donations depuis la base de données
        donationList = dbHelper.getAll();
        filteredDonationList = new ArrayList<>(donationList); // Initialiser la liste filtrée avec toutes les donations

        // Créer l'adapter pour la ListView avec la liste des donations
        donationAdapter = new DonationAdapter(this, filteredDonationList);
        donationListView.setAdapter(donationAdapter);

        // Ajouter un TextWatcher pour capturer les entrées dans la barre de recherche
        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override
            public void afterTextChanged(Editable editable) {
                String query = editable.toString().trim().toLowerCase();
                filterDonations(query); // Appliquer le filtrage en fonction du texte saisi
            }
        });
    }

    // Fonction de filtrage des donations par type de sang
    private void filterDonations(String query) {
        filteredDonationList.clear();

        // Parcourir la liste de donations et filtrer par type de sang
        for (DonationModel donation : donationList) {
            if (donation.getType().toLowerCase().contains(query)) {
                filteredDonationList.add(donation);
            }
        }

        // Notifier l'adapter pour qu'il mette à jour la ListView
        donationAdapter.notifyDataSetChanged();
    }
}
