package es.iescarrillo.ishoppinglist;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetalleActivity extends AppCompatActivity {
    TextView textViewNombre;
    TextView textViewInfo;
    Button button;
    Button buttonIrAProducto;
    TextView textViewEstado;
    Intent intent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detalle);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        intent = getIntent();
        Producto producto = (Producto) intent.getSerializableExtra("producto");

        textViewNombre = findViewById(R.id.activity_textview_nombre_producto);
        textViewInfo = findViewById(R.id.activity_second_textview_info_producto);

        textViewNombre.setText(producto.getNombreProducto());
        textViewInfo.setText(producto.getNotaInformativa());

        TextView textViewEstado = findViewById(R.id.textViewEstadoProducto);
        if (producto.isEstadoCompra()) {
            textViewEstado.setText("Pendiente");
            textViewEstado.setBackgroundColor(ContextCompat.getColor(this, android.R.color.holo_red_light));
        } else {
            textViewEstado.setText("Comprado");
            textViewEstado.setBackgroundColor(ContextCompat.getColor(this, android.R.color.holo_green_light));
        }

        button = findViewById(R.id.activity_detalle_button);
        button.setOnClickListener(v -> volver());

        buttonIrAProducto = findViewById(R.id.activity_detalle_button_editar_producto);
        buttonIrAProducto.setOnClickListener(v -> irAEditarProducto());


    }

    /**
     * Método que vuelve a la pantalla principal.
     */
    public void volver() {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }

    /**
     * Método que abre la pantalla para editar el producto.
     */
    public void irAEditarProducto() {
        Producto producto = (Producto) intent.getSerializableExtra("producto");
        Intent intentIrAEditar = new Intent(this, EditarProductoActivity.class);
        intentIrAEditar.putExtra("producto", producto);
        startActivity(intentIrAEditar);
    }
}
