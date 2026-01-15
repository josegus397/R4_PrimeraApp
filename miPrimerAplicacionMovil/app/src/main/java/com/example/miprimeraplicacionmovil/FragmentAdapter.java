package com.example.miprimeraplicacionmovil;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import java.util.Arrays;
import java.util.List;
public class FragmentAdapter extends FragmentStateAdapter {
    private final List<ProductoFragment> fragments;
    public FragmentAdapter(FragmentActivity fa, Restaurante restaurante) {
        super(fa);
        fragments = Arrays.asList(
                ProductoFragment.newInstance(restaurante.comidas),
                ProductoFragment.newInstance(restaurante.bebidas),
                ProductoFragment.newInstance(restaurante.complementos)
        ); }
    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return fragments.get(position);
    }
    @Override
    public int getItemCount() {
        return 3;
    }
    public void filterCurrentFragment(int index, String query) {
        if (index >= 0 && index < fragments.size()) {
            fragments.get(index).filter(query);
        }
    }
}

