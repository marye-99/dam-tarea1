package com.example.raizcuadradaapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etNumero;
    Button btnCalcular;
    TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNumero = findViewById(R.id.etNumero);
        btnCalcular = findViewById(R.id.btnCalcular);
        tvResultado = findViewById(R.id.tvResultado);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcularRaiz();
            }
        });
    }

    private void calcularRaiz() {
        String input = etNumero.getText().toString().trim();

        // Validación de campo vacío
        if (input.isEmpty()) {
            Toast.makeText(this, "Ingrese un número", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double numero = Double.parseDouble(input);

            // Validación de número negativo
            if (numero < 0) {
                Toast.makeText(this, "No se puede calcular la raíz de un número negativo", Toast.LENGTH_SHORT).show();
                return;
            }

            // Calcular raíz con 2 decimales
            double raiz = Math.sqrt(numero);
            tvResultado.setText(String.format("Resultado: %.2f", raiz));

        } catch (NumberFormatException e) {
            // Si hay letras u otros caracteres
            Toast.makeText(this, "Entrada inválida. Ingrese solo números.", Toast.LENGTH_SHORT).show();
        }
    }
}
