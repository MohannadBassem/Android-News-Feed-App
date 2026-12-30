package com.example.finalprototypeudacitynewsapp;

import android.app.LoaderManager;
import android.content.Context;
import android.content.Intent;
import android.content.Loader;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity
        implements LoaderManager.LoaderCallbacks<List<TheNewsAppGetMethods>> {

    private static final String GUARDIAN_API_URL = "https://content.guardianapis.com/search";
    private static final int NEWS_LOADER_ID = 1;

    private TheAdapter theAdapter;
    private TextView emptyStateTextView;
    private View loadingIndicator;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView listView = findViewById(R.id.TheListView);
        emptyStateTextView = findViewById(R.id.TheTextView);
        loadingIndicator = findViewById(R.id.TheProgressBar);
        listView.setEmptyView(emptyStateTextView);

        theAdapter = new TheAdapter(this, new ArrayList<>());
        listView.setAdapter(theAdapter);

        listView.setOnItemClickListener((adapterView, view, position, l) -> {
            TheNewsAppGetMethods item = theAdapter.getItem(position);
            if (item == null || item.getTheNewsLink() == null || item.getTheNewsLink().isEmpty()) {
                return;
            }
            Uri uri = Uri.parse(item.getTheNewsLink());
            Intent intent = new Intent(Intent.ACTION_VIEW, uri);
            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivity(intent);
            } else {
                Toast.makeText(this, "No browser app found to open this article.", Toast.LENGTH_SHORT).show();
            }
        });

        if (isNetworkConnected()) {
            LoaderManager loaderManager = getLoaderManager();
            loaderManager.initLoader(NEWS_LOADER_ID, null, this);
        } else {
            loadingIndicator.setVisibility(View.GONE);
            emptyStateTextView.setText("No internet connection. Please check your network and try again.");
        }
    }

    private boolean isNetworkConnected() {
        ConnectivityManager connectivityManager =
                (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        if (connectivityManager == null) {
            return false;
        }
        NetworkInfo networkInfo = connectivityManager.getActiveNetworkInfo();
        return networkInfo != null && networkInfo.isConnected();
    }

    @Override
    public Loader<List<TheNewsAppGetMethods>> onCreateLoader(int id, Bundle args) {
        return new TheLoaderOfNews(this, buildUri());
    }

    @Override
    public void onLoadFinished(Loader<List<TheNewsAppGetMethods>> loader,
                               List<TheNewsAppGetMethods> newsList) {
        loadingIndicator.setVisibility(View.GONE);
        emptyStateTextView.setText("No news articles found.");
        theAdapter.clear();

        if (newsList != null && !newsList.isEmpty()) {
            theAdapter.addAll(newsList);
        }
    }

    @Override
    public void onLoaderReset(Loader<List<TheNewsAppGetMethods>> loader) {
        theAdapter.clear();
    }

    public String buildUri() {
        Uri baseUri = Uri.parse(GUARDIAN_API_URL);
        Uri.Builder uriBuilder = baseUri.buildUpon();
        uriBuilder.appendQueryParameter("show-tags", "contributor");
        uriBuilder.appendQueryParameter("api-key", "test");
        return uriBuilder.toString();
    }
}
