package com.example.przelicznikwalut;

import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    private EditText poleKwota;
    private Spinner spinnerz, spinnerna;
    private Button przyciskPrzelicz;
    private TextView tekstWynik;
    private ImageView flagaz, flagana;

    private final String[] waluty = {"PLN", "EUR", "USD", "GBP"};

    private final double EUR = 4.30;
    private final double USD = 4.00;
    private final double GBP = 5.00;

    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        poleKwota = findViewById(R.id.poleKwota);
        spinnerz = findViewById(R.id.spinnerz);
        spinnerna = findViewById(R.id.spinnerna);
        przyciskPrzelicz = findViewById(R.id.przyciskPrzelicz);
        tekstWynik = findViewById(R.id.tekstWynik);
        flagaz = findViewById(R.id.flagaz);
        flagana = findViewById(R.id.flagana);

        prefs = getSharedPreferences("dane", MODE_PRIVATE);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, waluty);

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        spinnerz.setAdapter(adapter);
        spinnerna.setAdapter(adapter);


        spinnerz.setSelection(prefs.getInt("z", 0));
        spinnerna.setSelection(prefs.getInt("na", 0));

        spinnerz.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            public void onItemSelected(AdapterView<?> adapterView, android.view.View view, int i, long l) { zmienFlage(flagaz, waluty[i]); convert(); }
            public void onNothingSelected(AdapterView<?> adapterView) {}
        });

        spinnerna.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            public void onItemSelected(AdapterView<?> adapterView, android.view.View view, int i, long l) { zmienFlage(flagana, waluty[i]); convert(); }
            public void onNothingSelected(AdapterView<?> adapterView) {}
        });

        poleKwota.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            public void onTextChanged(CharSequence s, int start, int before, int count) { convert(); }
            public void afterTextChanged(Editable s) {}
        });

        przyciskPrzelicz.setOnClickListener(v -> convert());
    }

    private void zmienFlage(ImageView img, String kod) {
        switch (kod) {
            case "PLN": img.setImageResource(R.drawable.pl);
                break;
            case "EUR": img.setImageResource(R.drawable.eu);
                break;
            case "USD": img.setImageResource(R.drawable.us);
                break;
            case "GBP": img.setImageResource(R.drawable.gb);
                break;
        }
    }

    private void convert() {
        String sKwota = poleKwota.getText().toString();

        if (sKwota.isEmpty()) {
            tekstWynik.setText("Wynik:");
            return;
        }

        double kwota = Double.parseDouble(sKwota);

        String z = spinnerz.getSelectedItem().toString();
        String na = spinnerna.getSelectedItem().toString();

        SharedPreferences.Editor e = prefs.edit();
        e.putInt("z", spinnerz.getSelectedItemPosition());
        e.putInt("na", spinnerna.getSelectedItemPosition());
        e.apply();

        double PLN = 0;

        switch (z) {
            case "PLN": PLN = kwota;
                break;
            case "EUR": PLN = kwota * EUR;
                break;
            case "USD": PLN = kwota * USD;
                break;
            case "GBP": PLN = kwota * GBP;
                break;
        }

        double wynik = 0;

        switch (na) {
            case "PLN": wynik = PLN;
                break;
            case "EUR": wynik = PLN / EUR;
                break;
            case "USD": wynik = PLN / USD;
                break;
            case "GBP": wynik = PLN / GBP;
                break;
        }

        tekstWynik.setText("Wynik: " + wynik + " " + na);
    }

}