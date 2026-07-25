package com.example.assignment7;


import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProductDetailActivity extends AppCompatActivity {

    ImageView image;
    TextView name, price, description;
    Button btnCart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        image = findViewById(R.id.imgProduct);
        name = findViewById(R.id.txtName);
        price = findViewById(R.id.txtPrice);
        description = findViewById(R.id.txtDescription);
        btnCart = findViewById(R.id.btnCart);

        int img = getIntent().getIntExtra("image", 0);
        String productName = getIntent().getStringExtra("name");
        String productDescription = getIntent().getStringExtra("description");
        int productPrice = getIntent().getIntExtra("price", 0);

        image.setImageResource(img);
        name.setText(productName);
        price.setText("₹" + productPrice);
        description.setText(productDescription);

        btnCart.setOnClickListener(v -> {

            Product product = new Product(
                    img,
                    productName,
                    productDescription,
                    productPrice
            );

            Cart.cartList.add(product);

            Toast.makeText(ProductDetailActivity.this,
                    "Product Added To Cart",
                    Toast.LENGTH_SHORT).show();
        });
    }
}