package com.example.productlist;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.productsRecyclerView);

        List<Product> products = new ArrayList<>();
        products.add(new Product("Chleb", 4.50f));
        products.add(new Product("Masło", 8.20f));
        products.add(new Product("Ser", 12.00f));
        products.add(new Product("Jabłka", 3.99f));
        products.add(new Product("Mleko", 4.10f));
        products.add(new Product("Czekolada", 7.20f));
        products.add(new Product("Sok", 5.30f));
        products.add(new Product("Makaron", 6.40f));
        products.add(new Product("Kawa", 24.90f));
        products.add(new Product("Herbata", 12.99f));

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new ProductAdapter(products));
    }
}
