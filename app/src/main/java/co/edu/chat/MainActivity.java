package co.edu.chat;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnCliente, btnEmpleado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnCliente = findViewById(R.id.btnCliente);
        btnEmpleado = findViewById(R.id.btnEmpleado);

        // Abrir la actividad del cliente
        btnCliente.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ClienteActivity.class);
            startActivity(intent);
        });

        // Abrir la actividad del empleado
        btnEmpleado.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, EmpleadoActivity.class);
            startActivity(intent);
        });
    }
}
