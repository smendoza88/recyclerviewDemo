package com.smendoza.recyclerframentexample;

import android.os.Bundle;
import android.view.View;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.bumptech.glide.Glide;

public class DetailFragment extends Fragment {

  private static final String ARG_TITLE = "arg_title";
  private static final String ARG_IMAGE_URL = "arg_image_url";
  private static final String ARG_DESCRIPTION = "arg_description";

  public DetailFragment() {
    // Required empty constructor
  }

  public static DetailFragment newInstance(String title, String imageUrl, String description) {
    DetailFragment fragment = new DetailFragment();
    Bundle args = new Bundle();
    args.putString(ARG_TITLE, title);
    args.putString(ARG_IMAGE_URL, imageUrl);
    args.putString(ARG_DESCRIPTION, description);
    fragment.setArguments(args);
    return fragment;
  }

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

    Button backButton = view.findViewById(R.id.backButton);
    ImageView detailImage = view.findViewById(R.id.detailImage);
    TextView detailTitle = view.findViewById(R.id.detailTitle);
    TextView detailDescription = view.findViewById(R.id.detailDescription);

    backButton.setOnClickListener(v -> {
      requireActivity().getSupportFragmentManager().popBackStack();
    });

    if (getArguments() != null) {
      String title = getArguments().getString(ARG_TITLE);
      String imageUrl = getArguments().getString(ARG_IMAGE_URL);
      String description = getArguments().getString(ARG_DESCRIPTION);

      detailTitle.setText(title);
      detailDescription.setText(description);

      Glide.with(requireContext())
          .load(imageUrl)
          .placeholder(R.drawable.ic_launcher_foreground)
          .error(R.drawable.ic_launcher_foreground)
          .into(detailImage);
    }
  }
}
