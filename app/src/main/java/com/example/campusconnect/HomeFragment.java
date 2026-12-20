package com.example.campusconnect;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.fragment.app.Fragment;

public class HomeFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_home, container, false);
        v.findViewById(R.id.btnCallAdmission).setOnClickListener(x -> {
            startActivity(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:0511234567")));
        });
        v.findViewById(R.id.btnWebsite).setOnClickListener(x -> {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com")));
        });
        v.findViewById(R.id.btnNotice).setOnClickListener(x -> {
            Toast.makeText(getContext(), "Admissions are open! Visit Admission Office.", Toast.LENGTH_LONG).show();
        });
        return v;
    }
}