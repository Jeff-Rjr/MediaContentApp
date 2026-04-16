package com.example.mediacontentapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mediacontentapp.R;
import com.example.mediacontentapp.models.NewsItem;
import java.util.List;

public class FeaturedAdapter extends
        RecyclerView.Adapter<FeaturedAdapter.FeaturedViewHolder> {

    List<NewsItem> featuredList;
    OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(int index);
    }

    public FeaturedAdapter(List<NewsItem> featuredList,
                           OnItemClickListener listener) {
        this.featuredList = featuredList;
        this.listener     = listener;
    }

    public static class FeaturedViewHolder extends RecyclerView.ViewHolder {
        TextView textFeaturedCategory, textFeaturedTitle;

        public FeaturedViewHolder(@NonNull View itemView) {
            super(itemView);
            textFeaturedCategory = itemView.findViewById(R.id.textFeaturedCategory);
            textFeaturedTitle    = itemView.findViewById(R.id.textFeaturedTitle);
        }
    }

    @NonNull
    @Override
    public FeaturedViewHolder onCreateViewHolder(@NonNull ViewGroup parent,
                                                 int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_featured, parent, false);
        return new FeaturedViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FeaturedViewHolder holder,
                                 int position) {
        NewsItem item = featuredList.get(position);
        holder.textFeaturedCategory.setText(item.category);
        holder.textFeaturedTitle.setText(item.title);
        holder.itemView.setOnClickListener(v -> listener.onItemClick(position));
    }

    @Override
    public int getItemCount() {
        return featuredList.size();
    }
}
