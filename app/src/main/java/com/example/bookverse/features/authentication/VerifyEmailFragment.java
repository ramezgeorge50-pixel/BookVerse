package com.example.bookverse.features.authentication;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.bookverse.R;
import com.example.bookverse.databinding.FragmentVerifyEmailBinding;


public class VerifyEmailFragment extends Fragment {
    private FragmentVerifyEmailBinding binding ;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
         binding = FragmentVerifyEmailBinding.inflate(inflater, container, false);

        return binding.getRoot();
    }
}