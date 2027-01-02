package com.example.bookverse.features.authentication;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.bookverse.R;
import com.example.bookverse.databinding.FragmentAuthChoiceBinding;
import com.example.bookverse.databinding.FragmentAuthChoiceBindingImpl;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;


public class AuthChoiceFragment extends Fragment {

    private FragmentAuthChoiceBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = FragmentAuthChoiceBinding.inflate(inflater, container, false);

        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.loginButton.setOnClickListener(v ->
                Navigation.findNavController(v).navigate(R.id.action_authChoiceFragment_to_loginFragment)
        );

        binding.registerButton.setOnClickListener(v ->
                Navigation.findNavController(v).navigate(R.id.action_authChoiceFragment_to_registerFragment)
        );

        binding.guestButton.setOnClickListener(v -> {
            requireContext().getSharedPreferences("BookVersePreferences", 0).edit().putBoolean("is_guest", true).apply();
            Navigation.findNavController(v).navigate(R.id.action_authChoiceFragment_to_homeFragment);
        });
    }
}