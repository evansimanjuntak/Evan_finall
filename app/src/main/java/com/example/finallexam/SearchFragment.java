package com.example.finallexam;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.finallexam.adapter.ProductAdapter;
import com.example.finallexam.database.DatabaseHelper;
import com.example.finallexam.model.Product;
import com.example.finallexam.utils.SessionManager;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;

import java.util.List;

public class SearchFragment extends Fragment implements ProductAdapter.OnWishlistToggleListener {

    private EditText etSearchQuery;
    private ImageButton btnClearSearch;
    private Spinner spinnerCategory;
    private ChipGroup chipGroupPrice;
    private LinearLayout layoutCustomPrice;
    private TextInputEditText etMinPrice, etMaxPrice;
    private MaterialButton btnApplyCustomPrice, btnResetFilters;
    private TextView tvResultsSummary;
    private RecyclerView rvSearchResults;
    private LinearLayout layoutEmptyResults;

    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;
    private ProductAdapter productAdapter;

    private final String[] categories = new String[]{"All Categories", "Gadget", "Electronics", "Fashion", "Home"};

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_search, container, false);

        databaseHelper = new DatabaseHelper(requireContext());
        sessionManager = new SessionManager(requireContext());

        initViews(view);
        setupSpinner();
        setupRecyclerView();
        setupListeners();

        performSearch();

        return view;
    }

    private void initViews(View view) {
        etSearchQuery = view.findViewById(R.id.etSearchQuery);
        btnClearSearch = view.findViewById(R.id.btnClearSearch);
        spinnerCategory = view.findViewById(R.id.spinnerCategory);
        chipGroupPrice = view.findViewById(R.id.chipGroupPrice);
        layoutCustomPrice = view.findViewById(R.id.layoutCustomPrice);
        etMinPrice = view.findViewById(R.id.etMinPrice);
        etMaxPrice = view.findViewById(R.id.etMaxPrice);
        btnApplyCustomPrice = view.findViewById(R.id.btnApplyCustomPrice);
        btnResetFilters = view.findViewById(R.id.btnResetFilters);
        tvResultsSummary = view.findViewById(R.id.tvResultsSummary);
        rvSearchResults = view.findViewById(R.id.rvSearchResults);
        layoutEmptyResults = view.findViewById(R.id.layoutEmptyResults);
    }

    private void setupSpinner() {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);
    }

    private void setupRecyclerView() {
        productAdapter = new ProductAdapter(this);
        rvSearchResults.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvSearchResults.setAdapter(productAdapter);
    }

    private void setupListeners() {
        etSearchQuery.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                btnClearSearch.setVisibility(s.length() > 0 ? View.VISIBLE : View.GONE);
                performSearch();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        etSearchQuery.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                performSearch();
                return true;
            }
            return false;
        });

        btnClearSearch.setOnClickListener(v -> {
            etSearchQuery.setText("");
            performSearch();
        });

        spinnerCategory.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                performSearch();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        chipGroupPrice.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.chipPriceCustom) {
                layoutCustomPrice.setVisibility(View.VISIBLE);
            } else {
                layoutCustomPrice.setVisibility(View.GONE);
                performSearch();
            }
        });

        btnApplyCustomPrice.setOnClickListener(v -> performSearch());

        btnResetFilters.setOnClickListener(v -> resetAllFilters());
    }

    private void resetAllFilters() {
        etSearchQuery.setText("");
        spinnerCategory.setSelection(0);
        chipGroupPrice.check(R.id.chipPriceAll);
        etMinPrice.setText("");
        etMaxPrice.setText("");
        layoutCustomPrice.setVisibility(View.GONE);
        performSearch();
    }

    private void performSearch() {
        String query = etSearchQuery.getText() != null ? etSearchQuery.getText().toString().trim() : "";

        String selectedCategory = spinnerCategory.getSelectedItem() != null ? spinnerCategory.getSelectedItem().toString() : "All Categories";
        if (selectedCategory.equals("All Categories")) {
            selectedCategory = "All";
        }

        Double minPrice = null;
        Double maxPrice = null;

        int checkedChipId = chipGroupPrice.getCheckedChipId();
        if (checkedChipId == R.id.chipPriceBelow1k) {
            maxPrice = 1000.0;
        } else if (checkedChipId == R.id.chipPrice1kTo10k) {
            minPrice = 1000.0;
            maxPrice = 10000.0;
        } else if (checkedChipId == R.id.chipPriceBelow100k) {
            maxPrice = 100000.0;
        } else if (checkedChipId == R.id.chipPriceCustom) {
            String minStr = etMinPrice.getText() != null ? etMinPrice.getText().toString().trim() : "";
            String maxStr = etMaxPrice.getText() != null ? etMaxPrice.getText().toString().trim() : "";

            if (!minStr.isEmpty()) {
                try {
                    minPrice = Double.parseDouble(minStr);
                } catch (NumberFormatException ignored) {
                }
            }
            if (!maxStr.isEmpty()) {
                try {
                    maxPrice = Double.parseDouble(maxStr);
                } catch (NumberFormatException ignored) {
                }
            }
        }

        long userId = sessionManager.getUserId();
        List<Product> results = databaseHelper.searchProducts(userId, query, selectedCategory, minPrice, maxPrice);

        productAdapter.setProducts(results);

        if (results.isEmpty()) {
            rvSearchResults.setVisibility(View.GONE);
            layoutEmptyResults.setVisibility(View.VISIBLE);
            tvResultsSummary.setText("0 products found");
        } else {
            rvSearchResults.setVisibility(View.VISIBLE);
            layoutEmptyResults.setVisibility(View.GONE);
            tvResultsSummary.setText("Found " + results.size() + " product(s)");
        }
    }

    @Override
    public void onWishlistToggle(Product product, int position) {
        long userId = sessionManager.getUserId();
        if (userId <= 0) {
            Toast.makeText(requireContext(), "Please log in to manage wishlist", Toast.LENGTH_SHORT).show();
            return;
        }

        if (product.isInWishlist()) {
            boolean removed = databaseHelper.removeFromWishlist(userId, product.getId());
            if (removed) {
                product.setInWishlist(false);
                productAdapter.notifyItemChanged(position);
                Toast.makeText(requireContext(), "Removed from wishlist", Toast.LENGTH_SHORT).show();
            }
        } else {
            boolean added = databaseHelper.addToWishlist(userId, product.getId());
            if (added) {
                product.setInWishlist(true);
                productAdapter.notifyItemChanged(position);
                Toast.makeText(requireContext(), "Added to wishlist!", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        performSearch(); // Refresh wishlist states on return
    }
}
