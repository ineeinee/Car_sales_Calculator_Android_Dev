package com.example.prelim_nisortado_543;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        /// Declaration
        Button Calculate, Clear, Exit;
        EditText Name, Years, Salary, Sales;
        TextView Rate, total, Net;

        /// Initialize Buttons
        Calculate = findViewById(R.id.btnCompute);
        Clear = findViewById(R.id.btnClear);
        Exit = findViewById(R.id.btnExit);

        /// Initialize EditTexts
        Name = findViewById(R.id.edtName);
        Years = findViewById(R.id.edtYear);
        Salary = findViewById(R.id.edtSalary);
        Sales = findViewById(R.id.edtSales);

        /// Initialize TextViews
        Rate = findViewById(R.id.tvRate);
        total = findViewById(R.id.tvTotal);
        Net = findViewById(R.id.tvNet);

        // Compute Button
        Calculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    // Get raw inputs
                    String nameInput = Name.getText().toString().trim();
                    String yearsInput = Years.getText().toString().trim();
                    String salaryInput = Salary.getText().toString().trim();
                    String salesInput = Sales.getText().toString().trim();

                    // Check for empty fields
                    if (nameInput.isEmpty()) {
                        throw new IllegalArgumentException("Agent Name is required!");
                    }
                    if (yearsInput.isEmpty()) {
                        throw new IllegalArgumentException("Years of Service is required!");
                    }
                    if (salaryInput.isEmpty()) {
                        throw new IllegalArgumentException("Monthly Salary is required!");
                    }
                    if (salesInput.isEmpty()) {
                        throw new IllegalArgumentException("Sales Amount is required!");
                    }

                    // Validate Agent Name (letters only)
                    if (!nameInput.matches("[a-zA-Z\\s]+")) {
                        throw new IllegalArgumentException("Invalid input in Agent Name! Only letters allowed.");
                    }

                    // Parse numeric inputs with field-specific checks
                    int years;
                    double salary;
                    double sales;

                    try {
                        years = Integer.parseInt(yearsInput);
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid input in Years of Service! Must be a number.");
                    }

                    try {
                        salary = Double.parseDouble(salaryInput);
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid input in Monthly Salary! Must be a number.");
                    }

                    try {
                        sales = Double.parseDouble(salesInput);
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid input in Sales Amount! Must be a number.");
                    }

                    // Commission logic
                    double commissionRate;
                    if (sales >= 300000 && years > 5) {
                        commissionRate = 0.06;
                    } else if (sales >= 300000 && years <= 5) {
                        commissionRate = 0.04;
                    } else if (sales < 300000 && years > 5) {
                        commissionRate = 0.05;
                    } else {
                        commissionRate = 0.03;
                    }

                    double commission = sales * commissionRate;
                    double netPay = salary + commission;

                    // Display results
                    Rate.setText((commissionRate * 100) + "%");
                    total.setText(String.valueOf(commission));
                    Net.setText(String.valueOf(netPay));

                    Toast.makeText(MainActivity.this, "Calculation Successful!", Toast.LENGTH_SHORT).show();

                } catch (IllegalArgumentException e) {
                    // Show the specific error message
                    Toast.makeText(MainActivity.this, e.getMessage(), Toast.LENGTH_LONG).show();
                } catch (Exception e) {
                    // Catch any other unexpected errors
                    Toast.makeText(MainActivity.this, "Unexpected error occurred. Please try again.", Toast.LENGTH_LONG).show();
                }
            }
        });

        // Clear Button
        Clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Name.setText("");
                Years.setText("");
                Salary.setText("");
                Sales.setText("");
                Rate.setText("Commission Rate:");
                total.setText("Total Commission:");
                Net.setText("Net Pay:");
                Toast.makeText(MainActivity.this, "Cleared!", Toast.LENGTH_SHORT).show();
            }
        });

        // Exit Button
        Exit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // closes the activity
            }
        });
    }
}