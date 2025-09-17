package com.amortutor.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.amortutor.R;
import com.amortutor.models.Profile;
import com.bumptech.glide.Glide;
import com.firebase.ui.firestore.FirestoreRecyclerAdapter;
import com.firebase.ui.firestore.FirestoreRecyclerOptions;

public class PetPlantAdapter extends FirestoreRecyclerAdapter<Profile, PetPlantAdapter.ViewHolder> {

    public PetPlantAdapter(@NonNull FirestoreRecyclerOptions<Profile> options) {
        super(options);
    }

    @Override
    protected void onBindViewHolder(@NonNull ViewHolder holder, int position, @NonNull Profile model) {
        holder.tvName.setText(model.getName());
        holder.tvNextTask.setText(model.getNextTask());
        
        if (model.getAvatarUrl() != null && !model.getAvatarUrl().isEmpty()) {
            Glide.with(holder.itemView.getContext())
                 .load(model.getAvatarUrl())
                 .into(holder.ivAvatar);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_pet_plant_card, parent, false);
        return new ViewHolder(view);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivAvatar;
        TextView tvName;
        TextView tvNextTask;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivAvatar = itemView.findViewById(R.id.ivAvatar);
            tvName = itemView.findViewById(R.id.tvName);
            tvNextTask = itemView.findViewById(R.id.tvNextTask);
        }
    }
}
