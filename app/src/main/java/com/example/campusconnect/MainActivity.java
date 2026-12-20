package com.example.campusconnect;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        BottomNavigationView nav = findViewById(R.id.bottomNav);
        load(new HomeFragment());
        nav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) load(new HomeFragment());
            else if (id == R.id.nav_departments) load(new DepartmentFragment());
            else if (id == R.id.nav_contact) load(new ContactFragment());
            return true;
        });
    }
    void load(Fragment f){
        getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, f).commit();
    }
}