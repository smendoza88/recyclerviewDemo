package com.smendoza.recyclerframentexample;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Arrays;
import java.util.List;

public class ListFragment extends Fragment {

  public ListFragment() {
    super(R.layout.fragment_list);
  }

  @Override
  public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
    super.onViewCreated(view, savedInstanceState);

    RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
    recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

    List<Item> data = Arrays.asList(
        new Item(
            "Apple",
            "https://upload.wikimedia.org/wikipedia/commons/1/15/Red_Apple.jpg",
            "A sweet, edible fruit produced by an apple tree."
        ),
        new Item(
            "Banana",
            "https://upload.wikimedia.org/wikipedia/commons/8/8a/Banana-Single.jpg",
            "A long curved fruit that grows in clusters and has soft pulpy flesh."
        ),
        new Item(
            "Cherry",
            "https://upload.wikimedia.org/wikipedia/commons/b/bb/Cherry_Stella444.jpg",
            "A small, round stone fruit that is typically bright or dark red."
        )
    );

    MyAdapter adapter = new MyAdapter(data, item -> {
      // Navigate to detail fragment on click
      DetailFragment detailFragment = DetailFragment.newInstance(
          item.getTitle(),
          item.getImageUrl(),
          item.getDescription()
      );

      requireActivity().getSupportFragmentManager().beginTransaction()
          .replace(R.id.fragmentContainerView, detailFragment)
          .addToBackStack(null)
          .commit();
    });

    recyclerView.setAdapter(adapter);
  }
}

