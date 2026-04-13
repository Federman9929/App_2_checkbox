package com.example.calc_checkbox;

// Herramientas necesarias de Android para la interfaz

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Variables para los elementos de la pantalla y nuestra clase lógica
    private EditText inputNumero1, inputNumero2;
    private CheckBox checkSuma, checkResta, checkMultiplicacion, checkDivision;
    private Button btnCalcular;
    private TextView textResultado;
    private Calculadora calculadora;

    // Este método se ejecuta automáticamente al abrir la aplicación
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicializamos nuestro objeto Calculadora
        calculadora = new Calculadora();

        // Enlazamos las variables de Java con los elementos del diseño XML
        inputNumero1 = findViewById(R.id.inputNumero1);
        inputNumero2 = findViewById(R.id.inputNumero2);
        checkSuma = findViewById(R.id.checkSuma);
        checkResta = findViewById(R.id.checkResta);
        checkMultiplicacion = findViewById(R.id.checkMultiplicacion);
        checkDivision = findViewById(R.id.checkDivision);
        btnCalcular = findViewById(R.id.btnCalcular);
        textResultado = findViewById(R.id.textResultado);

        // Activamos la restricción de los CheckBoxes
        configurarCheckBoxes();

        // Le decimos al botón qué hacer cuando lo presionen
        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                realizarCalculo();
            }
        });
    }

    // Lógica para obligar a que solo un CheckBox esté marcado a la vez
    private void configurarCheckBoxes() {
        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                CheckBox clicked = (CheckBox) view;
                if (clicked.isChecked()) {
                    // Desmarcamos los demás si uno es seleccionado
                    if (clicked != checkSuma) checkSuma.setChecked(false);
                    if (clicked != checkResta) checkResta.setChecked(false);
                    if (clicked != checkMultiplicacion) checkMultiplicacion.setChecked(false);
                    if (clicked != checkDivision) checkDivision.setChecked(false);
                }
            }
        };

        checkSuma.setOnClickListener(listener);
        checkResta.setOnClickListener(listener);
        checkMultiplicacion.setOnClickListener(listener);
        checkDivision.setOnClickListener(listener);
    }

    // Función principal que procesa los datos y muestra el resultado
    private void realizarCalculo() {
        String texto1 = inputNumero1.getText().toString();
        String texto2 = inputNumero2.getText().toString();

        // Validamos que el usuario haya escrito algo para evitar que la app falle
        if (texto1.isEmpty() || texto2.isEmpty()) {
            Toast.makeText(this, "Ingresa ambos números", Toast.LENGTH_SHORT).show();
            return;
        }

        // Convertimos el texto a números decimales
        double num1 = Double.parseDouble(texto1);
        double num2 = Double.parseDouble(texto2);
        double resultado = 0;
        boolean operacionValida = true;

        // Intentamos hacer el cálculo controlando posibles errores
        try {
            if (checkSuma.isChecked()) {
                resultado = calculadora.sumar(num1, num2);
            } else if (checkResta.isChecked()) {
                resultado = calculadora.restar(num1, num2);
            } else if (checkMultiplicacion.isChecked()) {
                resultado = calculadora.multiplicar(num1, num2);
            } else if (checkDivision.isChecked()) {
                resultado = calculadora.dividir(num1, num2);
            } else {
                operacionValida = false;
                Toast.makeText(this, "Por favor selecciona una operación", Toast.LENGTH_SHORT).show();
            }

            // Mostramos el resultado si se seleccionó una operación
            if (operacionValida) {
                textResultado.setText("Resultado: " + resultado);
            }
        } catch (ArithmeticException e) {
            // Si hay división por cero, mostramos el error sin que la app se cierre
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
            textResultado.setText("Error");
        }
    }
}