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

    List<String> data = Arrays.asList(
        "Apple",
        "Banana",
        "Cherry",
        "Date",
        "Elderberry",
        "Fig",
        "Grape",
        "Apple-1",
        "Banana-1",
        "Cherry-1",
        "Date-1",
        "Elderberry-1",
        "Fig-1",
        "Grape-1"
    );

    // You can use ANY drawable here
    int image = R.drawable.ic_launcher_foreground;

    recyclerView.setAdapter(new MyAdapter(data, image));
  }

  }

