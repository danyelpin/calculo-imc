package com.example.myapplication;

import android.content.Intent;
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

            if (strPesoP.isEmpty()){
                txtPesoP.setError("Informe o peso");
                txtPesoP.requestFocus();
                return;
            }
            if (strAlturaA.isEmpty()){
                txtAlturaA.setError("Informe o peso");
                txtAlturaA.requestFocus();
                return;
            }

            Double peso = Double.parseDouble(strPesoP);
            Double altura = Double.parseDouble(strAlturaA);
            Intent i = new Intent(getApplicationContext(), MainActivity2.class);
            i.putExtra("pesoUsr", peso);
            i.putExtra("alturaUsr", altura);
            startActivity(i);
        });

    }}


//EditText é o plain text


