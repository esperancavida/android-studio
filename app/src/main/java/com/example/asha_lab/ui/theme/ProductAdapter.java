package com.example.asha_lab.ui.theme;

import android.content.Context;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.asha_lab.R;

import java.util.ArrayList;
import java.util.List;

public class ProductAdapter extends BaseAdapter {
private ArrayList<Product> productList=new ArrayList<>();
public Context mContext;
public ProductAdapter(List<Product> datasList,Context context){
    productList.clear();//to avoid duplication of data
    productList.addAll(datasList);//add, addall
    mContext=context;
}

    @Override
    public int getCount() {
        return productList.size();//count no. of item,loops til lists size
    }

    @Override
    public Object getItem(int position) {
        return productList.get(position);//returns object
    }

    @Override
    public long getItemId(int position) {
        return position;//returns what position a item is in
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater layoutInflater= LayoutInflater.from(mContext);
        View view=layoutInflater.inflate(R.layout.adapter_product_grid_item,null);
        ProductListVH holder=new ProductListVH(view);
        holder.txtProductTitle.setText(productList.get(position).getProductTitle());
        holder.txtProductDescription.setText(productList.get(position).getProductDescription());
        holder.txtProductPrice.setText(productList.get(position).getProductPrice());
        holder.txtProductUnit.setText(productList.get(position).getProductUnit());
        holder.imgProduct.setImageDrawable(mContext.getResources().getDrawable(productList.get(position).getProductImage()));
        return view;
    }
    public static class ProductListVH{
    TextView txtProductTitle, txtProductDescription, txtProductPrice, txtProductUnit;
    ImageView imgProduct;
    public ProductListVH(View view){
        txtProductTitle=view.findViewById(R.id.txtProductTitle);
        txtProductDescription=view.findViewById(R.id.txtProductDescription);
        txtProductPrice=view.findViewById(R.id.txtProductPrice);
        txtProductUnit=view.findViewById(R.id.txtProductUnit);
        imgProduct=view.findViewById(R.id.imgProduct);
    }
    }
}
