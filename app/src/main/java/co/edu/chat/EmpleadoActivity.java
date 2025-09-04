package co.edu.chat;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class EmpleadoActivity extends AppCompatActivity {

    private TextView tvHistorial;
    private EditText etMensaje;
    private Button btnEnviar;
    private ArrayList<String> historial;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_empleado);

        tvHistorial = findViewById(R.id.tvHistorialEmpleado);
        etMensaje = findViewById(R.id.etMensajeEmpleado);
        btnEnviar = findViewById(R.id.btnEnviarEmpleado);

        // Recuperar historial
        historial = getIntent().getStringArrayListExtra("historial");
        if (historial == null) historial = new ArrayList<>();

        mostrarHistorial();

        btnEnviar.setOnClickListener(v -> {
            String mensaje = "Empleado: " + etMensaje.getText().toString();
            if (!mensaje.isEmpty()) {
                historial.add(mensaje);

                Intent intent = new Intent(EmpleadoActivity.this, ClienteActivity.class);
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
