package com.example.customlistview;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;


import java.util.List;


public class ToyAdapter extends ArrayAdapter<Toy> {
    private LayoutInflater inflater;


    public ToyAdapter(Context context, List<Toy> objects) {
        super(context, 0, objects);
        inflater = LayoutInflater.from(context);
    }


    private static class ViewHolder {
        ImageView ivProduct;
        TextView tvTitle;
        TextView tvSubTitle;
        TextView tvPrice;
    }


    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.custom_layout, parent, false);
            holder = new ViewHolder();
            holder.ivProduct = convertView.findViewById(R.id.ivProduct);
            holder.tvTitle = convertView.findViewById(R.id.tvTitle);
            holder.tvSubTitle = convertView.findViewById(R.id.tvSubTitle);
            holder.tvPrice = convertView.findViewById(R.id.tvPrice);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }


        Toy toy = getItem(position);
        if (toy != null) {
            holder.ivProduct.setImageResource(toy.getImageRes());
            holder.tvTitle.setText(toy.getTitle());
            holder.tvSubTitle.setText(toy.getSubtitle());
            holder.tvPrice.setText(toy.getPrice());
        }


        return convertView;
    }
}