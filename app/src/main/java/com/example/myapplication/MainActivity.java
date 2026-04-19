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































//textView = findViewById(R.id.tv);
// = findViewById(R.id.bntVoltar);
//editTextMin=findViewById(R.id.edMin);
//editTextMax=findViewById(R.id.edMax);
//textView.setText("jhnasjfdsjdf");

//button.setOnClickListener(v -> {
//TextView tv = (TextView)v;
//c++;
//textView.setText(Integer.toString(c));
           /* String strEdMin = editTextMin.getText().toString();
            String strEdMax = editTextMax.getText().toString();
            if(strEdMin.isEmpty()){
                editTextMin.setError("informe o valor min");
                editTextMin.requestFocus();
                return;
            }
            if(strEdMax.isEmpty()){
                editTextMax.setError("informe o valor min");
                editTextMax.requestFocus();
                return;
            }
            int min, max;
            min = Integer.parseInt(strEdMin);

            max = Integer.parseInt(strEdMax);

            Random random = new Random();

            random.nextInt();
            textView.setText(Integer.toString(random.nextInt(min,max)));*/


        /*buttonAvancar=findViewById(R.id.btnAvancar);
        buttonVoltar=findViewById(R.id.btnVoltar);
        imageView=findViewById(R.id.imageView);

        buttonAvancar.setOnClickListener(v -> {
            posicao++;
            if(posicao>=imagens.length){
                posicao=0;
            }
            imageView.setImageResource((imagens[posicao]));
        });

        buttonVoltar.setOnClickListener(v -> {
            posicao--;
            if(posicao<0){
                posicao=imagens.length-1;
            }
            imageView.setImageResource((imagens[posicao]));
        });

        }

        int posicao=0;
        @Override
    protected void onResume(){
        super.onResume();
        imageView.setImageResource(imagens[0]);*/


//TextView textView;
//EditText editTextMin, editTextMax;
//Button button;

//int c = 0;

//Button buttonAvancar, buttonVoltar;
//ImageView imageView;
//int imagens[] = new int[]{R.drawable.cachorro,
//        R.drawable.gardem,R.drawable.happy,
//        R.drawable.patinho,R.drawable.porquinho};