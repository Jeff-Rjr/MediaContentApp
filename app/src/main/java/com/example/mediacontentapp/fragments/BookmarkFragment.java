package com.example.mediacontentapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mediacontentapp.DataSource;
import com.example.mediacontentapp.R;
import com.example.mediacontentapp.adapters.NewsAdapter;

public class BookmarkFragment extends Fragment {

    RecyclerView recyclerBookmarks;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_bookmark, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerBookmarks = view.findViewById(R.id.recyclerBookmarks);

        // Reuse NewsAdapter since bookmarks display the same item layout
        NewsAdapter adapter = new NewsAdapter(DataSource.bookmarkList,
                index -> {
                    // Find the actual index in the full newsList
                    int actualIndex = DataSource.newsList
                            .indexOf(DataSource.bookmarkList.get(index));
                    Bundle bundle = new Bundle();
                    bundle.putInt("newsIndex", actualIndex);
                    // Navigate to detail from bookmark
                    androidx.navigation.Navigation.findNavController(view)
                            .navigate(R.id.action_home_to_detail, bundle);
                });

        recyclerBookmarks.setLayoutManager(
                new LinearLayoutManager(requireContext()));
        recyclerBookmarks.setAdapter(adapter);
    }

    @Override
    public void onResume() {
        super.onResume();
        // Refresh bookmarks list
        if (recyclerBookmarks.getAdapter() != null) {
            recyclerBookmarks.getAdapter().notifyDataSetChanged();
        }
    }
}
