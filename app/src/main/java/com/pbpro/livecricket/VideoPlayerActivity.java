package com.pbpro.livecricket;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

public class VideoPlayerActivity extends AppCompatActivity {


    Button btnHD, btnMedium, btnLow;
    ProgressBar progressBar;

    // ভিডিও লিংক রাখার জন্য ভেরিয়েবল
    String urlHD, urlMedium, urlLow;

    // আপনার সার্ভারের লিংক এখানে দিবেন
    String API_URL = "https://your-server-domain.com/api/video_links.json";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_player);
        btnHD = findViewById(R.id.btnHD);
        btnMedium = findViewById(R.id.btnMedium);
        btnLow = findViewById(R.id.btnLow);
        progressBar = findViewById(R.id.progressBar);

        // সার্ভার থেকে ডাটা আনা
        fetchVideoLinks();

        // বাটনে ক্লিক করলে প্লেয়ার অ্যাক্টিভিটিতে যাবে
        btnHD.setOnClickListener(v -> playVideo(urlHD));
        btnMedium.setOnClickListener(v -> playVideo(urlMedium));
        btnLow.setOnClickListener(v -> playVideo(urlLow));
    }

    private void fetchVideoLinks() {
        RequestQueue queue = Volley.newRequestQueue(this);

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET, API_URL, null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        progressBar.setVisibility(View.GONE); // লোডিং বন্ধ হবে
                        try {
                            // JSON থেকে লিংক বের করা (আপনার সার্ভারের key নাম অনুযায়ী পরিবর্তন করবেন)
                            urlHD = response.getString("hd_url");
                            urlMedium = response.getString("medium_url");
                            urlLow = response.getString("low_url");

                            // লিংক পেলে বাটনগুলো শো করবে
                            if(!urlHD.isEmpty()) btnHD.setVisibility(View.VISIBLE);
                            if(!urlMedium.isEmpty()) btnMedium.setVisibility(View.VISIBLE);
                            if(!urlLow.isEmpty()) btnLow.setVisibility(View.VISIBLE);

                        } catch (JSONException e) {
                            e.printStackTrace();

                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        progressBar.setVisibility(View.GONE);

                    }
                });

        queue.add(jsonObjectRequest);
    }

    private void playVideo(String url) {
        if (url != null && !url.isEmpty()) {
            //Intent intent = new Intent(MainActivity, VideoPlayerActivity.class);
            Intent intent = new Intent(VideoPlayerActivity.this, LiveStreamActivity.class);
            intent.putExtra("video_url", url);
            startActivity(intent);
        } else {
            Toast.makeText(this, "Link not available", Toast.LENGTH_SHORT).show();
        }
    }





    }


