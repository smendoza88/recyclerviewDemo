package com.smendoza.recyclerframentexample;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.ViewHolder> {

  private List<String> items;
  private int imageResId; // image to show for every row (can be dynamic later)

  public MyAdapter(List<String> items, int imageResId) {
    this.items = items;
    this.imageResId = imageResId;
  }

  public static class ViewHolder extends RecyclerView.ViewHolder {
    ImageView imageItem;
    TextView textItem;

    public ViewHolder(@NonNull View itemView) {
      super(itemView);
      imageItem = itemView.findViewById(R.id.imageItem);
      textItem = itemView.findViewById(R.id.textItem);
    }
  }

  @NonNull
  @Override
  public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
    View view = LayoutInflater.from(parent.getContext())
        .inflate(R.layout.item_card, parent, false);
    return new ViewHolder(view);
  }

  @Override
  public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
    holder.textItem.setText(items.get(position));
    holder.imageItem.setImageResource(imageResId);
  }

  @Override
  public int getItemCount() {
    return items.size();
  }
}
