package com.example.finallexam;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.finallexam.database.DatabaseHelper;
import com.example.finallexam.utils.SessionManager;
import com.google.android.material.button.MaterialButton;

public class ProfileFragment extends Fragment {

    private TextView tvProfileFullName, tvProfileUsername, tvProfileEmail, tvProfileWishlistCount;
    private MaterialButton btnLogout;

    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        databaseHelper = new DatabaseHelper(requireContext());
        sessionManager = new SessionManager(requireContext());

        tvProfileFullName = view.findViewById(R.id.tvProfileFullName);
        tvProfileUsername = view.findViewById(R.id.tvProfileUsername);
        tvProfileEmail = view.findViewById(R.id.tvProfileEmail);
        tvProfileWishlistCount = view.findViewById(R.id.tvProfileWishlistCount);
        btnLogout = view.findViewById(R.id.btnLogout);

        btnLogout.setOnClickListener(v -> performLogout());

        loadUserData();

        return view;
    }

    private void loadUserData() {
        tvProfileFullName.setText(sessionManager.getFullName());
        tvProfileUsername.setText("@" + sessionManager.getUsername());
        tvProfileEmail.setText(sessionManager.getEmail());

        long userId = sessionManager.getUserId();
        int count = databaseHelper.getWishlistCount(userId);
        tvProfileWishlistCount.setText(count + " item(s)");
    }

    private void performLogout() {
        sessionManager.logoutUser();
        Toast.makeText(requireContext(), "Logged out successfully", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(requireActivity(), LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        requireActivity().finish();
    }

    @Override
    public void onResume() {
        super.onResume();
        loadUserData();
    }
}
