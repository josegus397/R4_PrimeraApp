package com.example.miprimeraplicacionmovil;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ProductoFragment extends Fragment {
    private List<Producto> original;
    private List<Producto> filtrado;
    private RecyclerView recyclerView;
    private ProductoAdapter adapter;

    public static ProductoFragment newInstance(List<Producto> productos) {
        ProductoFragment fragment = new ProductoFragment();
        Bundle args = new Bundle();
        args.putSerializable("productos", new ArrayList<>(productos));
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_producto, container, false);
        recyclerView = v.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        original = (List<Producto>) getArguments().getSerializable("productos");
        filtrado = new ArrayList<>(original);
        adapter = new ProductoAdapter(filtrado, getContext());
        recyclerView.setAdapter(adapter);
        return v;
    }

    public void filter(String query) {
        filtrado.clear();
        for (Producto p : original) {
            if (p.nombre.toLowerCase().contains(query.toLowerCase())) {
                filtrado.add(p);
            }
        }
        adapter.notifyDataSetChanged();
    }
}

