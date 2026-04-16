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

public class RelatedAdapter extends
        RecyclerView.Adapter<RelatedAdapter.RelatedViewHolder> {

    List<NewsItem> relatedList;
    OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(int index);
    }

    public RelatedAdapter(List<NewsItem> relatedList,
                          OnItemClickListener listener) {
        this.relatedList = relatedList;
        this.listener    = listener;
    }

    public static class RelatedViewHolder extends RecyclerView.ViewHolder {
        TextView textRelatedCategory, textRelatedTitle;

        public RelatedViewHolder(@NonNull View itemView) {
            super(itemView);
            textRelatedCategory = itemView.findViewById(R.id.textRelatedCategory);
            textRelatedTitle    = itemView.findViewById(R.id.textRelatedTitle);
        }
    }

    @NonNull
    @Override
    public RelatedViewHolder onCreateViewHolder(@NonNull ViewGroup parent,
                                                int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_related, parent, false);
        return new RelatedViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RelatedViewHolder holder,
                                 int position) {
        NewsItem item = relatedList.get(position);
        holder.textRelatedCategory.setText(item.category);
        holder.textRelatedTitle.setText(item.title);
        holder.itemView.setOnClickListener(v -> listener.onItemClick(position));
    }

    @Override
    public int getItemCount() {
        return relatedList.size();
    }
}