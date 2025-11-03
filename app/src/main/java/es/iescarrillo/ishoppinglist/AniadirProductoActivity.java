package es.iescarrillo.ishoppinglist;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AniadirProductoActivity extends AppCompatActivity {
    EditText editTextNombre;
    EditText editTextNota;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_aniadir_producto);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editTextNombre = findViewById(R.id.activity_aniadir_producto_nombre);
        editTextNota = findViewById(R.id.activity_aniadir_producto_nota);
    }

    /**
     * Añade un nuevo producto a la lista si los campos están completos.
     *
     * @param v Vista que lanza el evento (botón Añadir Producto)
     */
    public void aniadirProducto(View v) {
        if (editTextNota.getText().toString().isEmpty() || editTextNombre.getText().toString().isEmpty()) {
            Toast.makeText(this, "Debes rellenar todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        Producto producto = new Producto(editTextNombre.getText().toString(), editTextNota.getText().toString(), true);
        Producto.listaProductos.add(producto);

        Toast.makeText(this, "Producto añadido con éxito", Toast.LENGTH_SHORT).show();

        editTextNombre.setText("");
        editTextNota.setText("");

        volver(v);
    }

    /**
     * Vuelve a la pantalla principal de la aplicación.
     *
     * @param view Vista que lanza el evento (botón Volver)
     */
    public void volver(View view) {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }
}
