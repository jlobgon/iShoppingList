package es.iescarrillo.ishoppinglist;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProductosPendientesActivity extends AppCompatActivity {
    Spinner spinner;
    Button buttonVolver;
    Button buttonAnadirPendientes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_productos_pendientes);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        spinner = findViewById(R.id.activity_productos_pendientes_spinner);
        buttonVolver = findViewById(R.id.activity_productos_pendientes_button_anadir_volver);
        buttonAnadirPendientes = findViewById(R.id.activity_productos_pendientes_button_anadir_pendientes);

        llenarSpiner();

        buttonVolver.setOnClickListener(v -> volver());
        buttonAnadirPendientes.setOnClickListener(v -> anadirPendientes());
    }

    /**
     * Llena el spinner con los productos que no están pendientes de compra.
     */
    private void llenarSpiner() {
        ArrayAdapter<Producto> adapter = new ArrayAdapter<>(
                this,
                androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
                Producto.listarProductosNoPendientes()
        );
        spinner.setAdapter(adapter);
    }

    /**
     * Vuelve a la pantalla principal (MainActivity).
     */
    public void volver() {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }

    /**
     * Marca como pendiente el producto seleccionado en el spinner.
     * Si no hay productos disponibles, muestra un mensaje de aviso.
     * Luego vuelve a la pantalla principal.
     */
    private void anadirPendientes() {
        if (spinner.getAdapter() == null || spinner.getAdapter().getCount() == 0) {
            Toast.makeText(this, "No hay productos disponibles", Toast.LENGTH_SHORT).show();
            return;
        }

        Producto producto = (Producto) spinner.getSelectedItem();

        for (Producto p : Producto.listaProductos) {
            if (producto.getId() == p.getId()) {
                p.setEstadoCompra(true);
            }
        }
        volver();
    }
}
