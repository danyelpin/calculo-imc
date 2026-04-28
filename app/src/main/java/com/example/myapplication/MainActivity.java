package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity  {

    EditText txtPesoP, txtAlturaA;
    Button btnCalcularImc;
    TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        txtPesoP = findViewById(R.id.txtPeso);
        txtAlturaA = findViewById(R.id.txtAltura);
        btnCalcularImc = findViewById(R.id.btnCalcular);
        textView = findViewById(R.id.tv);

        btnCalcularImc.setOnClickListener(v -> {

            String strPesoP = txtPesoP.getText().toString();
            String strAlturaA = txtAlturaA.getText().toString();

            if (!strPesoP.isEmpty() && !strAlturaA.isEmpty()) {

                double peso = Double.parseDouble(strPesoP);
                double altura = Double.parseDouble(strAlturaA);

                double imc = peso / (altura * altura);

                textView.setText("IMC: " + String.format("%.2f", imc));
            } else {
                textView.setText("Preencha os campos!");
            }
        });

    }}
