package edu.uph.m24si1.latihanjavakomponen;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        EditText etNilaiA = findViewById(R.id.etNilaiA);
        EditText etNilaiB = findViewById(R.id.etNilaiB);

        Button btnTambah = findViewById(R.id.btnTambah);
        Button btnKali = findViewById(R.id.btnKali);
        Button btnBagi = findViewById(R.id.btnBagi);

        TextView tvHasil = findViewById(R.id.tvHasil);

        btnTambah.setOnClickListener(v -> {
            double a = Double.parseDouble(etNilaiA.getText().toString());
            double b = Double.parseDouble(etNilaiB.getText().toString());

            double hasil = a + b;

            tvHasil.setText(String.valueOf(hasil));
        });

        btnKali.setOnClickListener(v -> {
            double a = Double.parseDouble(etNilaiA.getText().toString());
            double b = Double.parseDouble(etNilaiB.getText().toString());

            double hasil = a * b;

            tvHasil.setText(String.valueOf(hasil));
        });

        btnBagi.setOnClickListener(v -> {
            double a = Double.parseDouble(etNilaiA.getText().toString());
            double b = Double.parseDouble(etNilaiB.getText().toString());

            if (b != 0.0) {
                double hasil = a / b;
                tvHasil.setText(String.valueOf(hasil));
            } else {
                tvHasil.setText("Tidak bisa dibagi 0");
            }
        });
    }
}

