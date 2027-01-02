package com.example.bookverse.features.splash;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.bookverse.R;
import com.example.bookverse.databinding.FragmentSplashBinding;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;


public class SplashFragment extends Fragment {

    private FragmentSplashBinding binding ;
    private final Handler handler = new Handler(Looper.getMainLooper());

    private final Runnable navigationRunnable = () -> {
        if (!isAdded() || binding == null) {
            return;
        }

        SharedPreferences preferences = requireContext().getSharedPreferences("BookVersePreferences", Context.MODE_PRIVATE);

        boolean onboardingCompleted = preferences.getBoolean("onboarding_completed", false);

        NavController navController = Navigation.findNavController(requireView());

        if (!onboardingCompleted) {
            navController.navigate(R.id.action_splashFragment_to_onboardingFragment);
            return;
        }

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();

        if (user != null && user.isEmailVerified()) {

            navController.navigate(R.id.action_splashFragment_to_homeFragment);

        } else {
            FirebaseAuth.getInstance().signOut();
            preferences.edit().putBoolean("is_guest", false).apply();

            navController.navigate(R.id.action_splashFragment_to_authChoiceFragment);
        }
    };


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment

        binding = FragmentSplashBinding.inflate(inflater, container, false);

        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        handler.postDelayed(navigationRunnable, 5200);
    }

    @Override
    public void onDestroyView() {
        handler.removeCallbacks(navigationRunnable);
        binding = null;
        super.onDestroyView();
    }
}