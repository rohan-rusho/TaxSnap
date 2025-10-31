package com.app.relawanbaiduri;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText inputIncome, inputTaxRate;
    private AppCompatButton btnCalculateTaxSnap, btnCopyTaxSnap, btnShareTaxSnap, btnResetTaxSnap;
    private CardView resultCardTaxSnap;
    private TextView textTaxSnapResult;
    private String taxSnapResultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputIncome = findViewById(R.id.inputIncome);
        inputTaxRate = findViewById(R.id.inputTaxRate);
        btnCalculateTaxSnap = findViewById(R.id.btnCalculateTaxSnap);
        btnCopyTaxSnap = findViewById(R.id.btnCopyTaxSnap);
        btnShareTaxSnap = findViewById(R.id.btnShareTaxSnap);
        btnResetTaxSnap = findViewById(R.id.btnResetTaxSnap);
        resultCardTaxSnap = findViewById(R.id.resultCardTaxSnap);
        textTaxSnapResult = findViewById(R.id.textTaxSnapResult);

        btnCalculateTaxSnap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateTaxSnap();
            }
        });

        btnCopyTaxSnap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyTaxSnapResult();
            }
        });

        btnShareTaxSnap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareTaxSnapResult();
            }
        });

        btnResetTaxSnap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetAll();
            }
        });

        btnCopyTaxSnap.setVisibility(View.GONE);
        btnShareTaxSnap.setVisibility(View.GONE);
        resultCardTaxSnap.setVisibility(View.GONE);
    }

    private void calculateTaxSnap() {
        String incomeStr = inputIncome.getText().toString().trim();
        String taxRateStr = inputTaxRate.getText().toString().trim();

        if (TextUtils.isEmpty(incomeStr) || TextUtils.isEmpty(taxRateStr)) {
            taxSnapResultText = "Please enter both income and tax rate.";
            textTaxSnapResult.setText(taxSnapResultText);
            resultCardTaxSnap.setVisibility(View.VISIBLE);
            btnCopyTaxSnap.setVisibility(View.GONE);
            btnShareTaxSnap.setVisibility(View.GONE);
            return;
        }

        double income = Double.parseDouble(incomeStr);
        double taxRate = Double.parseDouble(taxRateStr);

        if (income <= 0 || taxRate < 0 || taxRate > 100) {
            taxSnapResultText = "Enter positive income and tax rate (0-100%).";
            textTaxSnapResult.setText(taxSnapResultText);
            resultCardTaxSnap.setVisibility(View.VISIBLE);
            btnCopyTaxSnap.setVisibility(View.GONE);
            btnShareTaxSnap.setVisibility(View.GONE);
            return;
        }

        double totalTax = income * (taxRate / 100.0);
        double netIncome = income - totalTax;

        taxSnapResultText = String.format(
                "Tax: %.2f\nNet Income: %.2f",
                totalTax, netIncome
        );

        textTaxSnapResult.setText(taxSnapResultText);
        resultCardTaxSnap.setVisibility(View.VISIBLE);
        btnCopyTaxSnap.setVisibility(View.VISIBLE);
        btnShareTaxSnap.setVisibility(View.VISIBLE);
    }

    private void copyTaxSnapResult() {
        if (!TextUtils.isEmpty(taxSnapResultText)) {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("TaxSnap Result", taxSnapResultText);
            clipboard.setPrimaryClip(clip);
            showToast("Result copied to clipboard");
        }
    }

    private void shareTaxSnapResult() {
        if (!TextUtils.isEmpty(taxSnapResultText)) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, taxSnapResultText);
            startActivity(Intent.createChooser(shareIntent, "Share Tax Calculation"));
        }
    }

    private void resetAll() {
        inputIncome.setText("");
        inputTaxRate.setText("");
        resultCardTaxSnap.setVisibility(View.GONE);
        btnCopyTaxSnap.setVisibility(View.GONE);
        btnShareTaxSnap.setVisibility(View.GONE);
        taxSnapResultText = "";
    }

    private void showToast(String msg) {
        android.widget.Toast.makeText(this, msg, android.widget.Toast.LENGTH_SHORT).show();
    }
}