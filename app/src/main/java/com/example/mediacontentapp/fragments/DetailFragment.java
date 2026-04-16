package com.example.mediacontentapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mediacontentapp.DataSource;
import com.example.mediacontentapp.R;
import com.example.mediacontentapp.adapters.RelatedAdapter;
import com.example.mediacontentapp.models.NewsItem;
import java.util.ArrayList;
import java.util.List;

public class DetailFragment extends Fragment {

    TextView textDetailCategory, textDetailTitle, textDetailDescription;
    Button buttonBookmark;
    RecyclerView recyclerRelated;
    NewsItem currentItem;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_detail, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        textDetailCategory    = view.findViewById(R.id.textDetailCategory);
        textDetailTitle       = view.findViewById(R.id.textDetailTitle);
        textDetailDescription = view.findViewById(R.id.textDetailDescription);
        buttonBookmark        = view.findViewById(R.id.buttonBookmark);
        recyclerRelated       = view.findViewById(R.id.recyclerRelated);

        // Get the index from HomeFragment
        int newsIndex = 0;
        if (getArguments() != null) {
            newsIndex = getArguments().getInt("newsIndex", 0);
        }

        currentItem = DataSource.newsList.get(newsIndex);

        textDetailCategory.setText(currentItem.category);
        textDetailTitle.setText(currentItem.title);
        textDetailDescription.setText(currentItem.description);

        // Update bookmark button
        updateBookmarkButton();

        buttonBookmark.setOnClickListener(v -> toggleBookmark());

        // Load related stories
        loadRelatedStories(view, newsIndex);
    }

    void updateBookmarkButton() {
        if (currentItem.isBookmarked) {
            buttonBookmark.setText("BOOKMARKED ✓");
            buttonBookmark.setBackgroundTintList(
                    requireContext().getColorStateList(
                            android.R.color.holo_green_dark));
        } else {
            buttonBookmark.setText("BOOKMARK THIS STORY");
            buttonBookmark.setBackgroundTintList(
                    requireContext().getColorStateList(
                            android.R.color.holo_blue_dark));
        }
    }

    void toggleBookmark() {
        if (currentItem.isBookmarked) {
            // Remove bookmark
            currentItem.isBookmarked = false;
            DataSource.bookmarkList.remove(currentItem);
            Toast.makeText(requireContext(),
                    "Bookmark removed.", Toast.LENGTH_SHORT).show();
        } else {
            // Add bookmark
            currentItem.isBookmarked = true;
            if (!DataSource.bookmarkList.contains(currentItem)) {
                DataSource.bookmarkList.add(currentItem);
            }
            Toast.makeText(requireContext(),
                    "Story bookmarked!", Toast.LENGTH_SHORT).show();
        }
        updateBookmarkButton();
    }

    void loadRelatedStories(View view, int currentIndex) {
        List<NewsItem> related = new ArrayList<>();

        for (int i = 0; i < DataSource.newsList.size(); i++) {
            if (i != currentIndex &&
                    DataSource.newsList.get(i).category
                            .equals(currentItem.category)) {
                related.add(DataSource.newsList.get(i));
            }
        }

        RelatedAdapter relatedAdapter = new RelatedAdapter(related,
                index -> {
                    // Find the actual index in the full list
                    int actualIndex = DataSource.newsList
                            .indexOf(related.get(index));
                    Bundle bundle = new Bundle();
                    bundle.putInt("newsIndex", actualIndex);
                    Navigation.findNavController(view)
                            .navigate(R.id.detailFragment, bundle);
                });

        recyclerRelated.setLayoutManager(
                new LinearLayoutManager(requireContext()));
        recyclerRelated.setAdapter(relatedAdapter);
    }
}
