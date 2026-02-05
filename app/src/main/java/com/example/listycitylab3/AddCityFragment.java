package com.example.listycitylab3;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

public class AddCityFragment extends DialogFragment {
    private OnFragmentInteractionListener listener;

    public interface OnFragmentInteractionListener {
        void onOkPressed(City newCity);
        void onEditPressed(City city, int position);
        void onDeletePressed(int position);
    }

    public static AddCityFragment newInstance(City city, int position) {
        Bundle args = new Bundle();
        args.putSerializable("city", city);
        args.putInt("position", position);
        AddCityFragment f = new AddCityFragment();
        f.setArguments(args);
        return f;
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        listener = (OnFragmentInteractionListener) context;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        View v = getLayoutInflater().inflate(R.layout.add_city_fragment_layout, null);
        EditText cityEdit = v.findViewById(R.id.city_name_edit);
        EditText provEdit = v.findViewById(R.id.province_name_edit);

        Bundle args = getArguments();
        boolean editing = args != null && args.containsKey("city");

        if (editing) {
            City c = (City) args.getSerializable("city");
            cityEdit.setText(c.getCityName());
            provEdit.setText(c.getProvinceName());
        }

        AlertDialog.Builder b = new AlertDialog.Builder(getContext())
                .setView(v)
                .setTitle(editing ? "Edit City" : "Add City")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("OK", (d, w) -> {
                    String name = cityEdit.getText().toString();
                    String prov = provEdit.getText().toString();
                    if (editing) {
                        City c = (City) args.getSerializable("city");
                        c.setCityName(name);
                        c.setProvinceName(prov);
                        listener.onEditPressed(c, args.getInt("position"));
                    } else {
                        listener.onOkPressed(new City(name, prov));
                    }
                });

        if (editing) b.setNeutralButton("Delete", (d, w) -> listener.onDeletePressed(args.getInt("position")));

        return b.create();
    }
}