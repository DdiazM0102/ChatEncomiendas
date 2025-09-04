package co.edu.chat;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ClienteActivity extends AppCompatActivity {

    private TextView tvHistorial;
    private EditText etMensaje;
    private Button btnEnviar;
    private ArrayList<String> historial;  // Historial compartido

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cliente);

        tvHistorial = findViewById(R.id.tvHistorialCliente);
        etMensaje = findViewById(R.id.etMensajeCliente);
        btnEnviar = findViewById(R.id.btnEnviarCliente);

        // Recuperar historial si viene desde empleado
        historial = getIntent().getStringArrayListExtra("historial");
        if (historial == null) historial = new ArrayList<>();

        mostrarHistorial();

        btnEnviar.setOnClickListener(v -> {
            String mensaje = "Cliente: " + etMensaje.getText().toString();
            if (!mensaje.isEmpty()) {
                historial.add(mensaje);

                Intent intent = new Intent(ClienteActivity.this, EmpleadoActivity.class);
                intent.putStringArrayListExtra("historial", historial);
                startActivity(intent);
            }
        });
    }

    private void mostrarHistorial() {
        StringBuilder sb = new StringBuilder();
        for (String msg : historial) {
            sb.append(msg).append("\n");
        }
        tvHistorial.setText(sb.toString());
    }
}
