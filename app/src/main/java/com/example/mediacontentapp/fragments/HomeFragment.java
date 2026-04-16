package com.example.mediacontentapp.fragments;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mediacontentapp.DataSource;
import com.example.mediacontentapp.R;
import com.example.mediacontentapp.adapters.FeaturedAdapter;
import com.example.mediacontentapp.adapters.NewsAdapter;
import com.example.mediacontentapp.models.NewsItem;
import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    RecyclerView recyclerFeatured, recyclerNews;
    EditText editSearch;
    Spinner spinnerCategory;
    NewsAdapter newsAdapter;
    String selectedCategory = "All";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        DataSource.init();

        recyclerFeatured = view.findViewById(R.id.recyclerFeatured);
        recyclerNews     = view.findViewById(R.id.recyclerNews);
        editSearch       = view.findViewById(R.id.editSearch);
        spinnerCategory  = view.findViewById(R.id.spinnerCategory);

        setupCategorySpinner();
        setupFeaturedRecyclerView(view);
        setupNewsRecyclerView(view);
        setupSearchBar();
    }

    void setupCategorySpinner() {
        String[] categories = {"All", "E-Sports", "Basketball", "News"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);

        spinnerCategory.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> parent,
                                               View view, int position, long id) {
                        selectedCategory = categories[position];
                        applyFilter();
                    }
                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {}
                });
    }

    void setupFeaturedRecyclerView(View view) {
        // Featured shows first 3 items
        List<NewsItem> featured = DataSource.newsList.subList(0, 3);
        FeaturedAdapter featuredAdapter = new FeaturedAdapter(featured,
                index -> navigateToDetail(view, index));

        recyclerFeatured.setLayoutManager(new LinearLayoutManager(
                requireContext(), LinearLayoutManager.HORIZONTAL, false));
        recyclerFeatured.setAdapter(featuredAdapter);
    }

    void setupNewsRecyclerView(View view) {
        newsAdapter = new NewsAdapter(DataSource.newsList,
                index -> navigateToDetail(view, index));
        recyclerNews.setLayoutManager(
                new LinearLayoutManager(requireContext()));
        recyclerNews.setAdapter(newsAdapter);
    }

    void setupSearchBar() {
        editSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start,
                                          int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start,
                                      int before, int count) {
                applyFilter();
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    void applyFilter() {
        String searchText = editSearch.getText().toString()
                .toLowerCase().trim();
        List<NewsItem> filtered = new ArrayList<>();

        for (NewsItem item : DataSource.newsList) {
            boolean matchesCategory = selectedCategory.equals("All")
                    || item.category.equals(selectedCategory);
            boolean matchesSearch   = item.title.toLowerCase()
                    .contains(searchText);

            if (matchesCategory && matchesSearch) {
                filtered.add(item);
            }
        }
        newsAdapter.updateList(filtered);
    }

    void navigateToDetail(View view, int index) {
        Bundle bundle = new Bundle();
        bundle.putInt("newsIndex", index);
        Navigation.findNavController(view)
                .navigate(R.id.action_home_to_detail, bundle);
    }
}