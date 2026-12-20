package com.example.campusconnect;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.*;
import androidx.fragment.app.Fragment;

public class ContactFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_contact, container, false);
        v.findViewById(R.id.btnCallCollege).setOnClickListener(x -> {
            startActivity(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:0511234567")));
        });
        v.findViewById(R.id.btnCollegeWebsite).setOnClickListener(x -> {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com")));
        });
        return v;
    }
}