package com.example.zakatgoldcalc;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    EditText etWeight, etValue;
    RadioButton rbKeep, rbWear;
    TextView tvGoldValue1, tvZakatableValue1, tvZakatPayable1;
    Button btnCalc, btnReset;
    RadioGroup rgType;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (View v, WindowInsetsCompat insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Toolbar myToolbar = (Toolbar) findViewById(R.id.my_toolbar);
        setSupportActionBar(myToolbar);
        // Disable the default title to use the custom centered TextView
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }

        etWeight = findViewById(R.id.etWeight);
        etValue = findViewById(R.id.etValue);
        rbKeep = findViewById(R.id.rbKeep);
        rbWear = findViewById(R.id.rbWear);
        tvGoldValue1 = findViewById(R.id.tvGoldValue1);
        tvZakatableValue1 = findViewById(R.id.tvZakatableValue1);
        tvZakatPayable1 = findViewById(R.id.tvZakatPayable1);
        btnCalc = findViewById(R.id.btnCalc);
        btnReset = findViewById(R.id.btnReset);

        btnCalc.setOnClickListener(v -> calculateZakat());
        btnReset.setOnClickListener(v -> clearFields());
    }

    // This method creates the options menu in the toolbar
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu, menu); // Your menu file
        return true;
    }

    // This method handles clicks on menu items
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle item selection
        if (item.getItemId() == R.id.menuAbout) {
            // This is where you will define the action for the "About" menu item
            Intent intent = new Intent(this, AboutActivity.class);
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void calculateZakat() {
        try {
            double weight = Double.parseDouble(etWeight.getText().toString());
            double price = Double.parseDouble(etValue.getText().toString());

            double uruf;

            if (rbKeep.isChecked()) {
                uruf = 85;
            } else if (rbWear.isChecked()) {
                uruf = 200;
            } else {
                Toast.makeText(this, "Please select gold type", Toast.LENGTH_SHORT).show();
                return;
            }

            // i. total value of gold
            double totalValue = weight * price;

            // ii. gold that is zakat payable
            double zakatWeight = weight - uruf;
            if (zakatWeight < 0) zakatWeight = 0;

            double zakatableValue = zakatWeight * price;

            // iii. total zakat (2.5%)
            double totalZakat = zakatableValue * 0.025;

            tvGoldValue1.setText(String.format("RM %.2f", totalValue));
            tvZakatableValue1.setText(String.format("RM %.2f", zakatableValue));
            tvZakatPayable1.setText(String.format("RM %.2f", totalZakat));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearFields() {
        etWeight.setText("");
        etValue.setText("");
        if(rgType != null) {
            rgType.clearCheck();
        }
        tvGoldValue1.setText("RM0.00");
        tvZakatableValue1.setText("RM0.00");
        tvZakatPayable1.setText("RM0.00");
    }
}
