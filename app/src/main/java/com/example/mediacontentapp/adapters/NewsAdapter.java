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

public class NewsAdapter extends
        RecyclerView.Adapter<NewsAdapter.NewsViewHolder> {

    List<NewsItem> newsList;
    OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(int index);
    }

    public NewsAdapter(List<NewsItem> newsList, OnItemClickListener listener) {
        this.newsList = newsList;
        this.listener = listener;
    }

    public static class NewsViewHolder extends RecyclerView.ViewHolder {
        TextView textNewsCategory, textNewsTitle, textNewsDescription;

        public NewsViewHolder(@NonNull View itemView) {
            super(itemView);
            textNewsCategory    = itemView.findViewById(R.id.textNewsCategory);
            textNewsTitle       = itemView.findViewById(R.id.textNewsTitle);
            textNewsDescription = itemView.findViewById(R.id.textNewsDescription);
        }
    }

    @NonNull
    @Override
    public NewsViewHolder onCreateViewHolder(@NonNull ViewGroup parent,
                                             int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_news, parent, false);
        return new NewsViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NewsViewHolder holder, int position) {
        NewsItem item = newsList.get(position);
        holder.textNewsCategory.setText(item.category);
        holder.textNewsTitle.setText(item.title);
        holder.textNewsDescription.setText(item.description);
        holder.itemView.setOnClickListener(v -> listener.onItemClick(position));
    }

    @Override
    public int getItemCount() {
        return newsList.size();
    }

    // Updates the list when a filter is applied
    public void updateList(List<NewsItem> filteredList) {
        newsList = filteredList;
        notifyDataSetChanged();
    }
}