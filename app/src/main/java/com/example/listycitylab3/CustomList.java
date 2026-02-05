package com.example.listycitylab3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;

public class CustomList extends ArrayAdapter<City> {
    private final Context context;
    public CustomList(Context context, ArrayList<City> cities) {
        super(context, 0, cities);
        this.context = context;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View view = (convertView != null) ? convertView :
                LayoutInflater.from(context).inflate(R.layout.content, parent, false);

        City city = getItem(position);
        TextView cityName = view.findViewById(R.id.city_text);
        TextView provinceName = view.findViewById(R.id.province_text);

        if (city != null) {
            cityName.setText(city.getCityName());
            provinceName.setText(city.getProvinceName());
        }

        return view;
    }
}