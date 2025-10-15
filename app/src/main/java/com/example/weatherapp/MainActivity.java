package com.example.weatherapp;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.weatherapp.databinding.ActivityMainBinding;

/**
 * Main screen for the Weather Lookup app.
 * Sprint 1: UI only (no networking). Shows placeholders after user taps Search.
 */
public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnSearch.setOnClickListener(v -> {
            String city = String.valueOf(binding.inputCity.getText()).trim();
            boolean useMetric = binding.unitsToggle.isChecked(); // true -> metric (°C), false -> imperial (°F)
            if (city.isEmpty()) {
                Toast.makeText(this, getString(R.string.msg_enter_city), Toast.LENGTH_SHORT).show();
                return;
            }
            // Sprint 1 behavior: reflect input to the result card (placeholder values)
            binding.tvCity.setText(city);
            binding.tvTemp.setText(useMetric ? "— °C" : "— °F");
            binding.tvDesc.setText(getString(R.string.msg_sprint2_placeholder));
        });
    }
}