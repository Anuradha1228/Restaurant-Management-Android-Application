package com.ashray.restaurant.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ashray.restaurant.R;
import com.ashray.restaurant.models.Offer;

import java.util.List;

/**
 * Adapter for horizontal offer cards.
 */
public class OfferAdapter extends RecyclerView.Adapter<OfferAdapter.VH> {

    private final List<Offer> offers;

    public OfferAdapter(List<Offer> offers) {
        this.offers = offers;
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_offer, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Offer offer = offers.get(position);
        h.tvTitle.setText(offer.getTitle());
        h.tvDescription.setText(offer.getDescription());
        h.tvDiscount.setText(offer.getDiscount());
    }

    @Override public int getItemCount() { return offers.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDescription, tvDiscount;
        VH(View v) {
            super(v);
            tvTitle = v.findViewById(R.id.tvOfferTitle);
            tvDescription = v.findViewById(R.id.tvOfferDescription);
            tvDiscount = v.findViewById(R.id.tvOfferDiscount);
        }
    }
}
