package com.example.booklibrary.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.booklibrary.R;

import java.util.ArrayList;

public class CardAdapter extends RecyclerView.Adapter<CardAdapter.CardViewHolder>{
    private Context context;
    private ArrayList book_title;

    public CardAdapter(Context context, ArrayList book_title){
        this.context = context;
        this.book_title = book_title;
    }


    @NonNull
    @Override
    public CardAdapter.CardViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.my_card, parent, false);
        return new CardAdapter.CardViewHolder(view);
    }


    @Override
    public void onBindViewHolder(@NonNull CardViewHolder holder, int position){
        holder.book_title.setText(String.valueOf(book_title.get(position)));

    }

    @Override
    public int getItemCount() {
        return book_title.size();
    }


    public class CardViewHolder extends RecyclerView.ViewHolder {
        TextView book_title;
        public CardViewHolder(@NonNull View itemView) {
            super(itemView);
            book_title = itemView.findViewById(R.id.book_title);
        }
    }
}


