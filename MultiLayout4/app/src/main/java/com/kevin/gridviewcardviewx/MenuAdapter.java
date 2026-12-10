package com.kevin.gridviewcardviewx;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class MenuAdapter extends BaseAdapter {

    private final Context context;
    private final List<MenuItem> data;

    public MenuAdapter(Context context, List<MenuItem> data) {
        this.context = context;
        this.data = data;
    }

    @Override
    public int getCount() {
        return data.size();
    }

    @Override
    public Object getItem(int position) {
        return data.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_menu, parent, false);
        }
        ImageView imgIcon = convertView.findViewById(R.id.imgIcon);
        TextView tvJudul = convertView.findViewById(R.id.tvJudul);

        MenuItem item = data.get(position);
        imgIcon.setImageResource(item.getIcon());
        tvJudul.setText(item.getJudul());
        return convertView;
    }
}
