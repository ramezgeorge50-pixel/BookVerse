package com.example.bookverse.features.onboarding;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.bookverse.R;
import com.example.bookverse.databinding.FragmentOnboardingBinding;
import com.google.android.material.chip.Chip;
import com.google.android.material.snackbar.Snackbar;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.HashSet;
import java.util.Set;


public class OnboardingFragment extends Fragment {

    FragmentOnboardingBinding binding ;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = FragmentOnboardingBinding.inflate(inflater, container, false);

        return binding.getRoot();
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.getStartedButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveInterestsAndContinue();
            }
        });
    }

    private void saveInterestsAndContinue() {

        Set<String> selectedGenres = new HashSet<>();

        for (int chipId : binding.genresChipGroup.getCheckedChipIds()) {

            Chip selectedChip = binding.genresChipGroup.findViewById(chipId);

            if (selectedChip != null) {
                selectedGenres.add(selectedChip.getText().toString());
            }
        }

        if (selectedGenres.isEmpty()) {
            Snackbar.make(requireView(), "Please select at least one genre", Snackbar.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences preferences = requireContext().getSharedPreferences("BookVersePreferences", Context.MODE_PRIVATE);

        preferences.edit()
                .putStringSet("selected_genres", selectedGenres)
                .putBoolean("onboarding_completed", true)
                .apply();

        NavController navController = Navigation.findNavController(requireView());

        navController.navigate(R.id.action_onboardingFragment_to_authChoiceFragment);
    }
}