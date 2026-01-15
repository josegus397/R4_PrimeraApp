package com.example.miprimeraplicacionmovil;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.io.Serializable;
import java.util.List;
public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ViewHolder> {
        List<Producto> productos;
        Context context;

        public ProductoAdapter(List<Producto> productos, Context context) {
            this.productos = productos;
            this.context = context;
        }

        @Override
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(context).inflate(R.layout.item_producto, parent, false);
            return new ViewHolder(v);
        }

        @Override
        public void onBindViewHolder(ViewHolder holder, int position) {
            Producto p = productos.get(position);
            holder.nombre.setText(p.nombre);
            holder.precio.setText("$" + p.precio);
            holder.itemView.setOnClickListener(v -> {
                Intent i = new Intent(context, ProductoActivity.class);
                i.putExtra("producto", (Serializable) p);
                context.startActivity(i);
            });
        }

        @Override
        public int getItemCount() {
            return productos.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView nombre, precio;
            ViewHolder(View itemView) {
                super(itemView);
                nombre = itemView.findViewById(R.id.txtNombre);
                precio = itemView.findViewById(R.id.txtPrecio);
            }
        }
    }

