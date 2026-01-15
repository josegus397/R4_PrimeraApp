package com.example.miprimeraplicacionmovil;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
public class RestauranteActivity extends AppCompatActivity {
    ViewPager2 viewPager;
    TabLayout tabLayout;
    SearchView searchView;
    FragmentAdapter adapter;
    Restaurante restaurante;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_restaurante);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        restaurante = (Restaurante) getIntent().getSerializableExtra("restaurante");
        getSupportActionBar().setTitle(restaurante.getNombre());

        tabLayout = findViewById(R.id.tabLayout);
        viewPager = findViewById(R.id.viewPager);
        adapter = new FragmentAdapter(this, restaurante);
        viewPager.setAdapter(adapter);
        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> {
                    if (position == 0) tab.setText("Comida");
                    else if (position == 1) tab.setText("Bebidas");
                    else tab.setText("Complementos");
                }).attach();
        int tabIndex = getIntent().getIntExtra("tab", 0);
        viewPager.setCurrentItem(tabIndex, false);}
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;}
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_search, menu);
        MenuItem searchItem = menu.findItem(R.id.action_search);
        searchView = (SearchView) searchItem.getActionView();
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override public boolean onQueryTextSubmit(String query) { return false; }
            @Override public boolean onQueryTextChange(String newText) {
                adapter.filterCurrentFragment(viewPager.getCurrentItem(), newText);
                return true;
            }
        });
        return true;
    }
}
