package com.w_15898874;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextLoanAmount, editTextEMI;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textLoanMonthsResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextLoanAmount = findViewById(R.id.editTextLoanAmount);
        editTextEMI = findViewById(R.id.editTextEMI);
        btnCalculate = findViewById(R.id.btnCalculateLoanMonths);
        btnCopy = findViewById(R.id.btnCopyLoanMonths);
        btnShare = findViewById(R.id.btnShareLoanMonths);
        btnReset = findViewById(R.id.btnResetLoanMonths);
        resultCard = findViewById(R.id.resultCardLoanMonths);
        textLoanMonthsResult = findViewById(R.id.textLoanMonthsResult);

        resultCard.setVisibility(View.VISIBLE);
        textLoanMonthsResult.setText("Months to finish will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateLoanMonths();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateLoanMonths() {
        String loanAmountStr = editTextLoanAmount.getText().toString().trim();
        String emiStr = editTextEMI.getText().toString().trim();

        if (loanAmountStr.isEmpty() || emiStr.isEmpty()) {
            Toast.makeText(this, "Enter both loan amount and EMI.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double loanAmount = Double.parseDouble(loanAmountStr);
            double emi = Double.parseDouble(emiStr);

            if (loanAmount <= 0 || emi <= 0) {
                resultText = "Loan and EMI must be positive.";
            } else {
                double months = loanAmount / emi;
                int roundedMonths = (int) Math.ceil(months);
                resultText = "Months to Finish: " + roundedMonths;
            }
            textLoanMonthsResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textLoanMonthsResult.setText("Months to finish will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("LoanMonths Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextLoanAmount.setText("");
        editTextEMI.setText("");
        resultText = "";
        textLoanMonthsResult.setText("Months to finish will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}