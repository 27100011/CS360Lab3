package com.example.listycitylab3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements AddCityFragment.OnFragmentInteractionListener {

    private ArrayList<City> dataList;
    private CustomList cityAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dataList = new ArrayList<>();
        dataList.add(new City("Edmonton", "AB"));
        dataList.add(new City("Vancouver", "BC"));

        cityAdapter = new CustomList(this, dataList);
        ((ListView) findViewById(R.id.city_list)).setAdapter(cityAdapter);

        ((ListView) findViewById(R.id.city_list)).setOnItemClickListener((p, v, pos, id) ->
                AddCityFragment.newInstance(dataList.get(pos), pos).show(getSupportFragmentManager(), "EDIT"));

        findViewById(R.id.add_city_button).setOnClickListener(v ->
                new AddCityFragment().show(getSupportFragmentManager(), "ADD"));
    }

    @Override
    public void onOkPressed(City newCity) {
        cityAdapter.add(newCity);
    }

    @Override
    public void onEditPressed(City city, int position) {
        cityAdapter.notifyDataSetChanged();
    }

    @Override
    public void onDeletePressed(int position) {
        dataList.remove(position);
        cityAdapter.notifyDataSetChanged();
    }
}