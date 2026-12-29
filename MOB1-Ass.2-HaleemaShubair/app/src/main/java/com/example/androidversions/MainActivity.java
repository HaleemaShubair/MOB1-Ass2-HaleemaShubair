package com.example.androidversions;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.androidversions.databinding.ActivityMainBinding;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private List<AndroidVersion> versions;
    private AndroidVersionAdapter adapter;
    private boolean sortByCodeName = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        versions = getAndroidVersions();
        adapter = new AndroidVersionAdapter(versions);

        binding.rvVersions.setLayoutManager(new LinearLayoutManager(this));
        binding.rvVersions.setAdapter(adapter);

        binding.btnSort.setOnClickListener(v -> {
            if (sortByCodeName) {
                Collections.sort(versions, Comparator.comparing(a -> a.codeName));
                binding.btnSort.setText("Sorted: A–Z (Tap for Version Desc)");
            } else {
                Collections.sort(versions, (a, b) -> Double.compare(
                        parseVersionNumber(b.version), parseVersionNumber(a.version)));
                binding.btnSort.setText("Sorted: Version Desc (Tap for A–Z)");
            }
            sortByCodeName = !sortByCodeName;
            adapter.notifyDataSetChanged();
        });
    }

    private double parseVersionNumber(String versionRange) {
        String firstPart = versionRange.split("[–-]")[0].trim();
        try {
            return Double.parseDouble(firstPart);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private List<AndroidVersion> getAndroidVersions() {
        List<AndroidVersion> list = new ArrayList<>();
        list.add(new AndroidVersion(R.drawable.ic_launcher_foreground, "Donut", "1.6"));
        list.add(new AndroidVersion(R.drawable.ic_launcher_foreground, "Éclair", "2.0 – 2.1"));
        list.add(new AndroidVersion(R.drawable.ic_launcher_foreground, "Froyo", "2.2 – 2.2.3"));
        list.add(new AndroidVersion(R.drawable.ic_launcher_foreground, "Gingerbread", "2.3 – 2.3.7"));
        list.add(new AndroidVersion(R.drawable.ic_launcher_foreground, "Honeycomb", "3.0 – 3.2.6"));
        list.add(new AndroidVersion(R.drawable.ic_launcher_foreground, "Ice Cream Sandwich", "4.0 – 4.0.4"));
        list.add(new AndroidVersion(R.drawable.ic_launcher_foreground, "Jelly Bean", "4.1 – 4.3.1"));
        list.add(new AndroidVersion(R.drawable.ic_launcher_foreground, "KitKat", "4.4 – 4.4.4"));
        list.add(new AndroidVersion(R.drawable.ic_launcher_foreground, "Lollipop", "5.0 – 5.1.1"));
        list.add(new AndroidVersion(R.drawable.ic_launcher_foreground, "Marshmallow", "6.0 – 6.0.1"));
        list.add(new AndroidVersion(R.drawable.ic_launcher_foreground, "Nougat", "7.0 – 7.1.2"));
        list.add(new AndroidVersion(R.drawable.ic_launcher_foreground, "Oreo", "8.0 – 8.1"));
        return list;
    }
}
