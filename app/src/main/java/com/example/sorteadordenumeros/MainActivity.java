package com.example.sorteadordenumeros;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.example.sorteadordenumeros.R;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    TextView textResultado;
    Button buttonSortear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textResultado = findViewById(R.id.textResultado);
        buttonSortear = findViewById(R.id.buttonSortear);

        buttonSortear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Random random = new Random();
                int numero = random.nextInt(100) + 1; // 1 a 100

                textResultado.setText("Número: " + numero);
            }
        });
    }
}