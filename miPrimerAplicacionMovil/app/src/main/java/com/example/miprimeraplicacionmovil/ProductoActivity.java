package com.example.miprimeraplicacionmovil;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProductoActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_producto);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Producto");

        Producto producto = (Producto) getIntent().getSerializableExtra("producto");

        ((TextView) findViewById(R.id.txtNombre)).setText(producto.nombre);
        ((TextView) findViewById(R.id.txtPrecio)).setText("$" + producto.precio);
        ((TextView) findViewById(R.id.txtDescripcion)).setText(producto.descripcion);
        ((ImageView) findViewById(R.id.imgProducto)).setImageResource(producto.imagenResId);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
