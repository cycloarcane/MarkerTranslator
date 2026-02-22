package com.example.markerapp;

import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    private TextView markerTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextInputEditText inputEditText = findViewById(R.id.inputEditText);
        markerTextView = findViewById(R.id.markerTextView);

        // Load and apply the custom font
        try {
            Typeface typeface = Typeface.createFromAsset(getAssets(), "marker_font.ttf");
            markerTextView.setTypeface(typeface);
        } catch (Exception e) {
            e.printStackTrace();
        }

        inputEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                markerTextView.setText(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }
}
