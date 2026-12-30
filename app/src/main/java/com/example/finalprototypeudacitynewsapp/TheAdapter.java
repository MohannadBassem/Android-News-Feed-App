package com.example.finalprototypeudacitynewsapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class TheAdapter extends ArrayAdapter<TheNewsAppGetMethods> {

    public TheAdapter(@NonNull Context context, @NonNull List<TheNewsAppGetMethods> news) {
        super(context, 0, news);
    }

    private static class ViewHolder {
        final TextView titleTextView;
        final TextView sectionTextView;
        final TextView authorTextView;
        final TextView dateTextView;

        ViewHolder(View view) {
            titleTextView = view.findViewById(R.id.TheNewsHeadText);
            sectionTextView = view.findViewById(R.id.TheNewsTypeText);
            authorTextView = view.findViewById(R.id.TheNewsAuthorText);
            dateTextView = view.findViewById(R.id.TheNewsDateText);
        }
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.theitems, parent, false);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        TheNewsAppGetMethods article = getItem(position);
        if (article == null) {
            return convertView;
        }

        holder.titleTextView.setText(article.getTheNewsTitle());
        holder.sectionTextView.setText(article.getTheNewsType());

        String author = article.getTheNewsAuthor();
        if (article.getTheNewsAuthorsCounter() > 1) {
            holder.authorTextView.setText("by " + author + ", and others");
        } else {
            holder.authorTextView.setText("by " + author);
        }

        String rawDate = article.getTheNewsDate();
        if (rawDate != null && !rawDate.isEmpty()) {
            int tIndex = rawDate.indexOf('T');
            holder.dateTextView.setText(tIndex > 0 ? rawDate.substring(0, tIndex) : rawDate);
        } else {
            holder.dateTextView.setText("");
        }

        return convertView;
    }
}
