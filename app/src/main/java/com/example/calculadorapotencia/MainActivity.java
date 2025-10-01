package com.example.calculadorapotencia;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText edtPotencia, edtTempoUso, edtPrecoKW;
    Button btnCalcular;
    TextView txtResposta, txtConsumo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        edtPotencia = findViewById(R.id.edtPotencia);
        edtTempoUso = findViewById(R.id.edtTempoUso);
        btnCalcular = findViewById(R.id.btnCalcular);
        edtPrecoKW = findViewById(R.id.edtPrecoKW);
        txtConsumo = findViewById(R.id.txtConsumo);
        txtResposta = findViewById(R.id.txtResposta);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double potencia, tempoUso, precoKW, custoEnergia, custoReais;
                potencia = Double.parseDouble(edtPotencia.getText().toString());
                tempoUso = Double.parseDouble(edtTempoUso.getText().toString());
                precoKW = Double.parseDouble(edtPrecoKW.getText().toString());

                custoEnergia= potencia*tempoUso/1000;
                custoReais= precoKW*custoEnergia;

                txtConsumo.setText("Consumo total: "+custoEnergia);
                txtResposta.setText("Custo total em reais: "+custoReais);
            }
        });

    }
}