package com.example.finalprototypeudacitynewsapp;

import android.text.TextUtils;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

public class TheQuery {

    private static final String LOG_TAG = TheQuery.class.getSimpleName();
    private static final int READ_TIMEOUT_MS = 10000;
    private static final int CONNECT_TIMEOUT_MS = 15000;

    private TheQuery() {
    }

    public static List<TheNewsAppGetMethods> TheDataFetcherNews(String requestUrl) {
        URL url = createUrl(requestUrl);
        String jsonResponse = null;
        try {
            jsonResponse = makeHttpRequest(url);
        } catch (IOException e) {
            Log.e(LOG_TAG, "Problem making the HTTP request.", e);
        }
        return extractFeatureFromJson(jsonResponse);
    }

    private static List<TheNewsAppGetMethods> extractFeatureFromJson(String newsJson) {
        List<TheNewsAppGetMethods> articles = new ArrayList<>();
        if (TextUtils.isEmpty(newsJson)) {
            return articles;
        }

        try {
            JSONObject root = new JSONObject(newsJson);
            JSONObject response = root.getJSONObject("response");
            JSONArray results = response.getJSONArray("results");

            for (int i = 0; i < results.length(); i++) {
                JSONObject article = results.getJSONObject(i);
                String title = article.optString("webTitle", "Untitled");
                String section = article.optString("sectionName", "General");
                String publishedDate = article.optString("webPublicationDate", "");
                String url = article.optString("webUrl", "");

                String author = "Unknown Author";
                int authorCount = 0;
                JSONArray tags = article.optJSONArray("tags");
                if (tags != null && tags.length() > 0) {
                    authorCount = tags.length();
                    JSONObject firstAuthor = tags.optJSONObject(0);
                    if (firstAuthor != null) {
                        author = firstAuthor.optString("webTitle", author);
                    }
                }

                articles.add(new TheNewsAppGetMethods(
                        title, section, publishedDate, url, author, authorCount
                ));
            }
        } catch (JSONException e) {
            Log.e(LOG_TAG, "Problem parsing the Guardian news JSON results.", e);
        }
        return articles;
    }

    private static URL createUrl(String stringUrl) {
        if (TextUtils.isEmpty(stringUrl)) {
            return null;
        }
        try {
            return new URL(stringUrl);
        } catch (MalformedURLException e) {
            Log.e(LOG_TAG, "Error building URL.", e);
            return null;
        }
    }

    private static String makeHttpRequest(URL url) throws IOException {
        String jsonResponse = "";
        if (url == null) {
            return jsonResponse;
        }

        HttpURLConnection urlConnection = null;
        InputStream inputStream = null;
        try {
            urlConnection = (HttpURLConnection) url.openConnection();
            urlConnection.setReadTimeout(READ_TIMEOUT_MS);
            urlConnection.setConnectTimeout(CONNECT_TIMEOUT_MS);
            urlConnection.setRequestMethod("GET");
            urlConnection.connect();

            if (urlConnection.getResponseCode() == HttpURLConnection.HTTP_OK) {
                inputStream = urlConnection.getInputStream();
                jsonResponse = readFromStream(inputStream);
            } else {
                Log.e(LOG_TAG, "Error response code: " + urlConnection.getResponseCode());
            }
        } catch (IOException e) {
            Log.e(LOG_TAG, "Problem retrieving the Guardian news JSON results.", e);
        } finally {
            if (urlConnection != null) {
                urlConnection.disconnect();
            }
            if (inputStream != null) {
                inputStream.close();
            }
        }
        return jsonResponse;
    }

    private static String readFromStream(InputStream inputStream) throws IOException {
        StringBuilder output = new StringBuilder();
        if (inputStream == null) {
            return output.toString();
        }
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(inputStream, Charset.forName("UTF-8"))
        );
        try {
            String line = reader.readLine();
            while (line != null) {
                output.append(line);
                line = reader.readLine();
            }
        } finally {
            reader.close();
        }
        return output.toString();
    }
}
