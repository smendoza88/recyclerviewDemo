package com.smendoza.recyclerframentexample;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.ViewHolder> {

  public interface OnItemClickListener {
    void onItemClick(Item item);
  }

  private List<Item> items;
  private OnItemClickListener listener;

  public MyAdapter(List<Item> items, OnItemClickListener listener) {
    this.items = items;
    this.listener = listener;
  }

  public static class ViewHolder extends RecyclerView.ViewHolder {
    ImageView imageItem;
    TextView textItem;

    public ViewHolder(@NonNull View itemView) {
      super(itemView);
      imageItem = itemView.findViewById(R.id.imageItem);
      textItem = itemView.findViewById(R.id.textItem);
    }

    public void bind(Item item, OnItemClickListener listener) {
      itemView.setOnClickListener(v -> {
        if (listener != null) {
          listener.onItemClick(item);
        }
      });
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
    Item item = items.get(position);

    holder.textItem.setText(item.getTitle());

    Glide.with(holder.itemView.getContext())
        .load(item.getImageUrl())
        .placeholder(R.drawable.ic_launcher_foreground)
        .error(R.drawable.ic_launcher_foreground)
        .into(holder.imageItem);

    holder.bind(item, listener);
  }

  @Override
  public int getItemCount() {
    return items.size();
  }
}

