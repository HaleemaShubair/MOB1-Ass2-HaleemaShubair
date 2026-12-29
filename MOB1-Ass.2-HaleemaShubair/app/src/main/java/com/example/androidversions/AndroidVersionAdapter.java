package com.example.androidversions;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.androidversions.databinding.ItemAndroidVersionBinding;
import com.google.android.material.snackbar.Snackbar;
import java.util.List;

public class AndroidVersionAdapter extends RecyclerView.Adapter<AndroidVersionAdapter.VersionViewHolder> {

    private final List<AndroidVersion> versionList;

    public AndroidVersionAdapter(List<AndroidVersion> versionList) {
        this.versionList = versionList;
    }

    @NonNull
    @Override
    public VersionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemAndroidVersionBinding binding = ItemAndroidVersionBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new VersionViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull VersionViewHolder holder, int position) {
        AndroidVersion item = versionList.get(position);
        holder.binding.ivLogo.setImageResource(item.imageResId);
        holder.binding.tvCodeName.setText(item.codeName);
        holder.binding.tvVersion.setText(item.version);

        int bgColor = (position % 2 == 0)
                ? Color.parseColor("#FFFFFF")
                : Color.parseColor("#EEF4FF");
        holder.binding.rowContainer.setBackgroundColor(bgColor);

        holder.itemView.setOnClickListener(v -> {
            String msg = "You selected: " + item.codeName + " (" + item.version + ")";
            Snackbar.make(v, msg, Snackbar.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return versionList.size();
    }

    public static class VersionViewHolder extends RecyclerView.ViewHolder {
        final ItemAndroidVersionBinding binding;

        VersionViewHolder(ItemAndroidVersionBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
