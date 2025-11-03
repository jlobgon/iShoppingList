package es.iescarrillo.ishoppinglist;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Spinner spinner;
    Button buttonAniadir;
    Button buttonAniadirPendiente;
    Button buttonDetalle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        spinner = findViewById(R.id.main_activity_spinner);
        buttonAniadir = findViewById(R.id.main_activity_boton_aniadir_productos);
        buttonAniadirPendiente = findViewById(R.id.main_activity_boton_pendiente);
        buttonDetalle = findViewById(R.id.main_activity_boton_detalle);

        llenarSpiner();
    }

    /**
     * Llena el spinner con la lista de productos pendientes.
     */
    private void llenarSpiner() {
        if (Producto.listaProductos.isEmpty()){
            Producto.listaProductos.add(new Producto("Leche", "Leche semidesnatada 1L", true));  // pendiente
            Producto.listaProductos.add(new Producto("Pan", "Pan integral sin sal", false));      // comprado
        }

        ArrayAdapter<Producto> adapter = new ArrayAdapter<>(
                this,
                androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
                Producto.listarProductosPendientes()
        );
        spinner.setAdapter(adapter);
    }

    /**
     * Abre la pantalla de detalle del producto seleccionado.
     *
     * @param view Vista del botón pulsado.
     */
    public void irADetalle(View view) {
        if (spinner.getAdapter() == null || spinner.getAdapter().getCount() == 0) {
            Toast.makeText(this, "Añade un Producto para poder ir a detalle", Toast.LENGTH_SHORT).show();
            return;
        }

        Producto producto = (Producto) spinner.getSelectedItem();

        Intent intent = new Intent(this, DetalleActivity.class);
        intent.putExtra("producto", producto);
        startActivity(intent);
    }

    /**
     * Abre la pantalla para añadir un nuevo producto.
     *
     * @param view Vista del botón pulsado.
     */
    public void irAAniadirProductos(View view) {
        Intent intent = new Intent(this, AniadirProductoActivity.class);
        startActivity(intent);
    }

    /**
     * Abre la pantalla de productos pendientes.
     *
     * @param view Vista del botón pulsado.
     */
    public void irAProductosPendientes(View view) {
        Intent intent = new Intent(this, ProductosPendientesActivity.class);
        startActivity(intent);
    }
}
