package com.example.taskmanager;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;

public class SettingsFragment extends Fragment {
    public SettingsFragment(){
        super(R.layout.fragment_settings);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // The whole settings UI is now drawn by Compose (SettingsScreen.kt)
        ComposeView composeView = view.findViewById(R.id.compose_view);
        SettingsCompose.show(composeView);

        // Old View-based code (kept for reference):
//        Button btnClear = view.findViewById(R.id.btn_clear_history);
//        btnClear.setOnClickListener(v->
//                new MaterialAlertDialogBuilder(requireContext())
//                        .setTitle("Clear history?")
//                        .setMessage("This removes your recently played songs.")
//                        .setNegativeButton("Cancel", null)              // null = just close
//                        .setPositiveButton("Clear", (dialog, which) ->
//                                Snackbar.make(view, "History cleared", Snackbar.LENGTH_SHORT)
//                                        .setAnchorView(requireActivity().findViewById(R.id.bottom_nav))
//                                        .show())
//                        .show());
//
//        MaterialSwitch switchDark = view.findViewById(R.id.switch_dark_mode);
//
//// 1. Show the current state
//        switchDark.setChecked(
//                AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES);
//
//// 2. React to changes
//        switchDark.setOnCheckedChangeListener((button, isChecked) ->
//                AppCompatDelegate.setDefaultNightMode(isChecked
//                        ? AppCompatDelegate.MODE_NIGHT_YES
//                        : AppCompatDelegate.MODE_NIGHT_NO));
    }
}
