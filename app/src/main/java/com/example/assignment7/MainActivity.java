package com.example.assignment7;


import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<Product> productList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);

        productList = new ArrayList<>();

        productList.add(new Product(R.drawable.mobile,
                "Samsung Galaxy",
                "8GB RAM, 128GB Storage",
                25000));

        productList.add(new Product(R.drawable.laptop,
                "HP Laptop",
                "Intel i5, 16GB RAM",
                55000));

        productList.add(new Product(R.drawable.watch,
                "Smart Watch",
                "Bluetooth Calling",
                3500));

        productList.add(new Product(R.drawable.headphone,
                "Wireless Headphone",
                "Noise Cancellation",
                2200));

        ProductAdapter adapter = new ProductAdapter(this, productList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if (item.getItemId() == R.id.cart) {
            startActivity(new Intent(this, CartActivity.class));
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}