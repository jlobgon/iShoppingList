package es.iescarrillo.ishoppinglist;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class EditarProductoActivity extends AppCompatActivity {
    EditText editTextNombre;
    EditText editTextNota;
    Button buttonEditarProducto;
    Button buttonVolver;
    CheckBox checkBox;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_editar_producto);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent intent = getIntent();
        Producto producto = (Producto) intent.getSerializableExtra("producto");

        editTextNombre = findViewById(R.id.activity_editar_producto_edit_text_nombre_producto);
        editTextNota = findViewById(R.id.activity_editar_producto_edit_text_nota_informativa);
        editTextNombre.setText(producto.getNombreProducto());
        editTextNota.setText(producto.getNotaInformativa());

        buttonEditarProducto = findViewById(R.id.activity_editar_producto_button_editar);
        buttonEditarProducto.setOnClickListener(v -> editarProducto(producto));

        buttonVolver = findViewById(R.id.activity_editar_producto_button_volver);
        buttonVolver.setOnClickListener(v -> salir(producto));

        checkBox = findViewById(R.id.checkBox);
    }

    /**
     * Edita los datos de un producto existente.
     *
     * @param producto Producto que se desea editar.
     */
    public void editarProducto(Producto producto) {
        if (editTextNota.getText().toString().isEmpty() || editTextNombre.getText().toString().isEmpty()) {
            Toast.makeText(this, "Debes rellenar todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        Producto productoEditado = null;

        for (Producto p : Producto.listaProductos) {
            if (p.getId() == producto.getId()) {
                p.setNombreProducto(editTextNombre.getText().toString());
                p.setNotaInformativa(editTextNota.getText().toString());
                p.setEstadoCompra(!checkBox.isChecked());
                productoEditado = p;
                break;
            }
        }

        if (productoEditado != null) {
            Toast.makeText(this, "Producto editado correctamente", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(this, DetalleActivity.class);
            intent.putExtra("producto", productoEditado);
            startActivity(intent);
        }
    }


    /**
     * Vuelve a la pantalla de detalle del producto sin guardar cambios.
     *
     * @param producto Producto que se mostrará en la pantalla de detalle.
     */
    public void salir(Producto producto) {
        Producto productoEditado = null;
        for (Producto producto1 : Producto.listaProductos) {
            if (producto.getId() == producto1.getId()) {
                productoEditado = producto1;
                break;
            }
        }

        Intent intent = new Intent(this, DetalleActivity.class);
        intent.putExtra("producto", productoEditado);
        startActivity(intent);


    }
}
