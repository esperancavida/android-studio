
package com.example.asha_lab.ui.theme;

import android.os.Bundle;
import android.widget.GridView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.asha_lab.R;

import java.util.ArrayList;

public class ProductGridActivity extends AppCompatActivity {

    private Toolbar toolbar;
    private GridView productGridView;
    private ProductAdapter productAdapter;
    private ArrayList<Product> productlist=new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_grid);
        setData();
        initToolbar();
        findViews();
    }

    private void initToolbar() {

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("Product Listview");

    }
    private void findViews(){
        productGridView=findViewById(R.id.productGridView);
        productAdapter=new ProductAdapter(productlist,ProductGridActivity.this);
        productGridView.setAdapter(productAdapter);
    }
    private void setData(){
        Product p1=new Product();
        Product p2=new Product();
        Product p3=new Product();
        Product p4=new Product();
        Product p5=new Product();
        p1.setProductTitle("Camera");
        p1.setProductUnit("Pcs");
        p1.setProductPrice("Rs. 35000");
        p1.setProductDescription("Capture sharp, vibrant memories in any light—without carrying bulky gear.");
        p1.setProductImage(R.drawable.camera);

        p2.setProductTitle("Shampoo");
        p2.setProductUnit("Pcs");
        p2.setProductPrice("Rs. 850");
        p2.setProductDescription("Gentle daily cleansing that leaves hair soft, shiny, and frizz-free.");
        p2.setProductImage(R.drawable.shampoo);

        p3.setProductTitle("Shoes");
        p3.setProductUnit("Pcs");
        p3.setProductPrice("Rs. 5000");
        p3.setProductDescription("All-day cushion and breathable support built for every mile.");
        p3.setProductImage(R.drawable.shoes);

        p4.setProductTitle("Thermos");
        p4.setProductUnit("Pcs");
        p4.setProductPrice("Rs. 1500");
        p4.setProductDescription("Keep coffee piping hot or water ice-cold all day long.");
        p4.setProductImage(R.drawable.thermos);

        p5.setProductTitle("Thermos");
        p5.setProductUnit("Pcs");
        p5.setProductPrice("Rs. 1800");
        p5.setProductDescription("Keep coffee piping hot or water ice-cold all day long.");
        p5.setProductImage(R.drawable.thermos);
        productlist.add(p1);
        productlist.add(p2);
        productlist.add(p3);
        productlist.add(p4);
        productlist.add(p5);
    }
}