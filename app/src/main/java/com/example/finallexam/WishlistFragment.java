package com.example.finallexam;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.finallexam.adapter.WishlistAdapter;
import com.example.finallexam.database.DatabaseHelper;
import com.example.finallexam.model.WishlistItem;
import com.example.finallexam.utils.SessionManager;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class WishlistFragment extends Fragment implements WishlistAdapter.OnRemoveWishlistListener {

    private TextView tvTotalItems, tvTotalValue;
    private RecyclerView rvWishlist;
    private LinearLayout layoutEmptyWishlist;

    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;
    private WishlistAdapter wishlistAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_wishlist, container, false);

        databaseHelper = new DatabaseHelper(requireContext());
        sessionManager = new SessionManager(requireContext());

        tvTotalItems = view.findViewById(R.id.tvTotalItems);
        tvTotalValue = view.findViewById(R.id.tvTotalValue);
        rvWishlist = view.findViewById(R.id.rvWishlist);
        layoutEmptyWishlist = view.findViewById(R.id.layoutEmptyWishlist);

        wishlistAdapter = new WishlistAdapter(this);
        rvWishlist.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvWishlist.setAdapter(wishlistAdapter);

        loadWishlistData();

        return view;
    }

    private void loadWishlistData() {
        long userId = sessionManager.getUserId();
        List<WishlistItem> items = databaseHelper.getWishlistByUserId(userId);

        wishlistAdapter.setWishlistItems(items);

        if (items.isEmpty()) {
            rvWishlist.setVisibility(View.GONE);
            layoutEmptyWishlist.setVisibility(View.VISIBLE);
            tvTotalItems.setText("0");
            tvTotalValue.setText("$0.00");
        } else {
            rvWishlist.setVisibility(View.VISIBLE);
            layoutEmptyWishlist.setVisibility(View.GONE);

            double totalValue = 0.0;
            for (WishlistItem item : items) {
                if (item.getProduct() != null) {
                    totalValue += item.getProduct().getPrice();
                }
            }

            tvTotalItems.setText(String.valueOf(items.size()));
            NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(Locale.US);
            tvTotalValue.setText(currencyFormat.format(totalValue));
        }
    }

    @Override
    public void onRemoveWishlist(WishlistItem wishlistItem, int position) {
        long userId = sessionManager.getUserId();
        boolean removed = databaseHelper.removeFromWishlist(userId, wishlistItem.getProductId());
        if (removed) {
            Toast.makeText(requireContext(), "Item removed from wishlist", Toast.LENGTH_SHORT).show();
            loadWishlistData();
        } else {
            Toast.makeText(requireContext(), "Failed to remove item", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        loadWishlistData();
    }
}
