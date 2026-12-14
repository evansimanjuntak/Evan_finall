package com.example.finallexam.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.finallexam.R;
import com.example.finallexam.model.Product;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    public interface OnWishlistToggleListener {
        void onWishlistToggle(Product product, int position);
    }

    private List<Product> productList = new ArrayList<>();
    private final OnWishlistToggleListener wishlistToggleListener;

    public ProductAdapter(OnWishlistToggleListener wishlistToggleListener) {
        this.wishlistToggleListener = wishlistToggleListener;
    }

    public void setProducts(List<Product> products) {
        this.productList = products;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product product = productList.get(position);
        holder.bind(product, wishlistToggleListener);
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    static class ProductViewHolder extends RecyclerView.ViewHolder {
        private final TextView tvProductName;
        private final TextView tvProductType;
        private final TextView tvProductDescription;
        private final TextView tvProductPrice;
        private final ImageButton btnWishlistToggle;
        private final ImageView ivProductIcon;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            tvProductName = itemView.findViewById(R.id.tvProductName);
            tvProductType = itemView.findViewById(R.id.tvProductType);
            tvProductDescription = itemView.findViewById(R.id.tvProductDescription);
            tvProductPrice = itemView.findViewById(R.id.tvProductPrice);
            btnWishlistToggle = itemView.findViewById(R.id.btnWishlistToggle);
            ivProductIcon = itemView.findViewById(R.id.ivProductIcon);
        }

        public void bind(Product product, OnWishlistToggleListener listener) {
            tvProductName.setText(product.getName());
            tvProductType.setText(product.getType());
            tvProductDescription.setText(product.getDescription());

            NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(Locale.US);
            tvProductPrice.setText(currencyFormat.format(product.getPrice()));

            if (product.isInWishlist()) {
                btnWishlistToggle.setImageResource(R.drawable.ic_wishlist_filled);
            } else {
                btnWishlistToggle.setImageResource(R.drawable.ic_wishlist_outline);
            }

            btnWishlistToggle.setOnClickListener(v -> {
                int pos = getBindingAdapterPosition();
                if (listener != null && pos != RecyclerView.NO_POSITION) {
                    listener.onWishlistToggle(product, pos);
                }
            });
        }
    }
}
