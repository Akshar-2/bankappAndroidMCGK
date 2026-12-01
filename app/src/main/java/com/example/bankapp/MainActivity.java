package com.example.bankapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etAmount;
    TextView tvBalance;
    Button btnDeposit, btnWithdraw, btnBalance;
    int balance = 1000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etAmount = findViewById(R.id.etAmount);
        tvBalance = findViewById(R.id.tvBalance);
        btnDeposit = findViewById(R.id.btnDeposit);
        btnWithdraw = findViewById(R.id.btnWithdraw);
        btnBalance = findViewById(R.id.btnBalance);

        // 1. DEPOSIT
        btnDeposit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int amt = Integer.parseInt(etAmount.getText().toString());
                balance = balance + amt;
                tvBalance.setText("Balance: Rs. " + balance);
                Toast.makeText(MainActivity.this, "Rs. " + amt + " Deposited", Toast.LENGTH_SHORT).show();
            }
        });

        // 2. WITHDRAW
        btnWithdraw.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int amt = Integer.parseInt(etAmount.getText().toString());
                if(amt > balance){
                    Toast.makeText(MainActivity.this, "Insufficient Balance", Toast.LENGTH_SHORT).show();
                } else {
                    balance = balance - amt;
                    tvBalance.setText("Balance: Rs. " + balance);
                    Toast.makeText(MainActivity.this, "Rs. " + amt + " Withdrawn", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // 3. CHECK BALANCE
        btnBalance.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Your Balance is Rs. " + balance, Toast.LENGTH_SHORT).show();
            }
        });
    }
}