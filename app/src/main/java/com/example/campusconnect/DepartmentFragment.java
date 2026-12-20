package com.example.campusconnect;
import android.content.Intent;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.fragment.app.Fragment;

public class DepartmentFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_department, container, false);
        ListView list = v.findViewById(R.id.listDepartments);
        String[] names = getResources().getStringArray(R.array.dept_names);
        list.setAdapter(new ArrayAdapter<>(getContext(), android.R.layout.simple_list_item_1, names));
        list.setOnItemClickListener((p, view, pos, id) -> {
            Intent i = new Intent(getContext(), DepartmentDetailActivity.class);
            i.putExtra("pos", pos);
            startActivity(i);
        });
        return v;
    }
}