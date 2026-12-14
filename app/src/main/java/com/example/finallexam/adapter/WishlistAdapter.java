package com.example.finallexam.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.finallexam.R;
import com.example.finallexam.model.Product;
import com.example.finallexam.model.WishlistItem;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class WishlistAdapter extends RecyclerView.Adapter<WishlistAdapter.WishlistViewHolder> {

    public interface OnRemoveWishlistListener {
        void onRemoveWishlist(WishlistItem wishlistItem, int position);
    }

    private List<WishlistItem> wishlistItems = new ArrayList<>();
    private final OnRemoveWishlistListener removeListener;

    public WishlistAdapter(OnRemoveWishlistListener removeListener) {
        this.removeListener = removeListener;
    }

    public void setWishlistItems(List<WishlistItem> items) {
        this.wishlistItems = items;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public WishlistViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_wishlist, parent, false);
        return new WishlistViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull WishlistViewHolder holder, int position) {
        WishlistItem item = wishlistItems.get(position);
        holder.bind(item, removeListener);
    }

    @Override
    public int getItemCount() {
        return wishlistItems.size();
    }

    static class WishlistViewHolder extends RecyclerView.ViewHolder {
        private final TextView tvWishlistName;
        private final TextView tvWishlistType;
        private final TextView tvWishlistDescription;
        private final TextView tvWishlistPrice;
        private final ImageButton btnRemoveWishlist;

        public WishlistViewHolder(@NonNull View itemView) {
            super(itemView);
            tvWishlistName = itemView.findViewById(R.id.tvWishlistName);
            tvWishlistType = itemView.findViewById(R.id.tvWishlistType);
            tvWishlistDescription = itemView.findViewById(R.id.tvWishlistDescription);
            tvWishlistPrice = itemView.findViewById(R.id.tvWishlistPrice);
            btnRemoveWishlist = itemView.findViewById(R.id.btnRemoveWishlist);
        }

        public void bind(WishlistItem wishlistItem, OnRemoveWishlistListener listener) {
            Product product = wishlistItem.getProduct();
            if (product != null) {
                tvWishlistName.setText(product.getName());
                tvWishlistType.setText(product.getType());
                tvWishlistDescription.setText(product.getDescription());

                NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(Locale.US);
                tvWishlistPrice.setText(currencyFormat.format(product.getPrice()));
            }

            btnRemoveWishlist.setOnClickListener(v -> {
                int pos = getBindingAdapterPosition();
                if (listener != null && pos != RecyclerView.NO_POSITION) {
                    listener.onRemoveWishlist(wishlistItem, pos);
                }
            });
        }
    }
}
