package com.smendoza.recyclerframentexample;


import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Arrays;
import java.util.List;

public class ListFragment extends Fragment {

  public ListFragment() {
    super(R.layout.fragment_list); // connects fragment to XML
  }

  @Override
  public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
    super.onViewCreated(view, savedInstanceState);

    RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
    recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

    List<Item> data = Arrays.asList(
        new Item("Apple", "https://upload.wikimedia.org/wikipedia/commons/1/15/Red_Apple.jpg"),
        new Item("Banana", "https://upload.wikimedia.org/wikipedia/commons/8/8a/Banana-Single.jpg"),
        new Item("Cherry",
            "https://upload.wikimedia.org/wikipedia/commons/b/bb/Cherry_Stella444.jpg")
    );

    recyclerView.setAdapter(new MyAdapter(data));
  }
}


