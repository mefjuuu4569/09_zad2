
package com.example.a08_wlasna_aplikacja_dwuekranowa;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.util.Random;

public class SummaryActivity extends AppCompatActivity {

    public static final String EXTRA_SIZE = "com.example.pizza.SIZE";
    public static final String EXTRA_TOPPINGS = "com.example.pizza.TOPPINGS";
    public static final String EXTRA_ADDRESS = "com.example.pizza.ADDRESS";
    public static final String EXTRA_PRICE = "com.example.pizza.PRICE";
    public static final String EXTRA_NUMBER = "com.example.pizza.NUMBER";

    private TextView tvSummary;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        String rozmiar = getIntent().getStringExtra(EXTRA_SIZE);
        setTitle(getString(R.string.title_order, rozmiar));

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        tvSummary = findViewById(R.id.tvSummary);
        tvSummary.setText(buildSummary());

        findViewById(R.id.btnConfirm).setOnClickListener(v -> confirm());
        findViewById(R.id.btnEdit).setOnClickListener(v -> finish());
        findViewById(R.id.btnShare).setOnClickListener(v -> share());
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private String buildSummary() {
        Intent i = getIntent();

        return getString(R.string.summary_format,
                i.getStringExtra(EXTRA_SIZE),
                i.getStringExtra(EXTRA_TOPPINGS),
                i.getStringExtra(EXTRA_ADDRESS),
                i.getIntExtra(EXTRA_PRICE, 0));
    }

    private void confirm() {
        String number = "P/" + (1000 + new Random().nextInt(9000));

        Intent result = new Intent();
        result.putExtra(EXTRA_NUMBER, number);

        setResult(RESULT_OK, result);
        finish();
    }

    private void share() {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, tvSummary.getText().toString());

        try {
            startActivity(Intent.createChooser(intent, getString(R.string.share_via)));
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, R.string.error_no_app, Toast.LENGTH_SHORT).show();
        }
    }
}
