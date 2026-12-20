package com.example.campusconnect;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class DepartmentDetailActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_department_detail);
        int pos = getIntent().getIntExtra("pos", 0);
        String name = getResources().getStringArray(R.array.dept_names)[pos];
        String hod = getResources().getStringArray(R.array.dept_hods)[pos];
        String room = getResources().getStringArray(R.array.dept_rooms)[pos];
        String phone = getResources().getStringArray(R.array.dept_phones)[pos];
        String prog = getResources().getStringArray(R.array.dept_programs)[pos];
        String desc = getResources().getStringArray(R.array.dept_descs)[pos];
        ((TextView) findViewById(R.id.tvDeptName)).setText(name);
        ((TextView) findViewById(R.id.tvHod)).setText("HOD: " + hod);
        ((TextView) findViewById(R.id.tvRoom)).setText("Room: " + room);
        ((TextView) findViewById(R.id.tvPhone)).setText("Phone: " + phone);
        ((TextView) findViewById(R.id.tvPrograms)).setText("Programs: " + prog);
        ((TextView) findViewById(R.id.tvDesc)).setText(desc);
        findViewById(R.id.btnCallDept).setOnClickListener(v -> {
            startActivity(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + phone)));
        });
        findViewById(R.id.btnDeptWeb).setOnClickListener(v -> {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com")));
        });
    }
}