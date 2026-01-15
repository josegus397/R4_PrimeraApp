package com.example.miprimeraplicacionmovil;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.PopupMenu;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class RestauranteAdapter extends RecyclerView.Adapter<RestauranteAdapter.ViewHolder> {
        List<Restaurante> originalList;
        List<Restaurante> filteredList;
        Context context;

        public RestauranteAdapter(List<Restaurante> list, Context context) {
            this.originalList = list;
            this.filteredList = new ArrayList<>(list);
            this.context = context;
        }

        @Override
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(context).inflate(R.layout.item_restaurante, parent, false);
            return new ViewHolder(v);
        }

        @Override
        public void onBindViewHolder(ViewHolder holder, int position) {
            Restaurante r = filteredList.get(position);
            holder.nombre.setText(r.nombre);
            holder.itemView.setOnClickListener(v -> abrirDetalles(r, 0));
            holder.itemView.setOnLongClickListener(v -> {
                mostrarMenu(holder.itemView, r);
                return true;
            });
        }

        private void mostrarMenu(View v, Restaurante r) {
            PopupMenu popup = new PopupMenu(context, v);
            popup.inflate(R.menu.menu_contextual);
            popup.setOnMenuItemClickListener(item -> {
                int tabIndex = 0;
                if (item.getItemId() == R.id.opcion_comidas) tabIndex = 0;
                else if (item.getItemId() == R.id.opcion_bebidas) tabIndex = 1;
                else if (item.getItemId() == R.id.opcion_complementos) tabIndex = 2;
                abrirDetalles(r, tabIndex);
                return true;
            });
            popup.show();
        }

    private void abrirDetalles(Restaurante r, int tabIndex) {
        Intent i = new Intent(context, RestauranteActivity.class);
        i.putExtra("restaurante", r);
        i.putExtra("tab", tabIndex);
        context.startActivity(i);
        }
        @Override
        public int getItemCount() {
            return filteredList.size();
        }
        public void filter(String text) {
            filteredList.clear();
            for (Restaurante r : originalList) {
                if (r.nombre.toLowerCase().contains(text.toLowerCase())) {
                    filteredList.add(r);
                }
            }
            notifyDataSetChanged();
        }
        class ViewHolder extends RecyclerView.ViewHolder {
            TextView nombre;
            ViewHolder(View itemView) {
                super(itemView);
                nombre = itemView.findViewById(R.id.txtNombre);
            }
        }
    }
