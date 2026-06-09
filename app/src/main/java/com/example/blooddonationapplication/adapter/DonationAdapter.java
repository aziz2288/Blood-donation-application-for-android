package com.example.blooddonationapplication.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import android.widget.ArrayAdapter;

import com.example.blooddonationapplication.R;
import com.example.blooddonationapplication.model.DonationModel;

import java.util.List;

public class DonationAdapter extends ArrayAdapter<DonationModel> {

    private Context context;
    private List<DonationModel> donations;

    public DonationAdapter(@NonNull Context context, @NonNull List<DonationModel> donations) {
        super(context, R.layout.donation_item, donations);
        this.context = context;
        this.donations = donations;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            // Inflate the donation_item layout
            convertView = LayoutInflater.from(context).inflate(R.layout.donation_item, parent, false);

            // Initialize ViewHolder
            holder = new ViewHolder();
            holder.type = convertView.findViewById(R.id.type);
            holder.quantity = convertView.findViewById(R.id.quantity);
            holder.status = convertView.findViewById(R.id.status);

            convertView.setTag(holder); // Store the holder in the view's tag
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        // Get the current donation
        DonationModel donation = donations.get(position);

        // Bind the data to the views
        holder.type.setText(donation.getType());
        holder.quantity.setText(String.valueOf(donation.getQuantity()));
        holder.status.setText(donation.getStatus());

        return convertView;
    }

    // ViewHolder to cache view references
    static class ViewHolder {
        TextView type;
        TextView quantity;
        TextView status;
    }
}
