package com.pbpro.livecricket;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btnWatchLive;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // বাটনটি খুঁজে বের করা
        btnWatchLive = findViewById(R.id.btnWatchLive);

        // বাটন ক্লিক লিসেনার সেট করা
        btnWatchLive.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // এখানে 'LiveStreamActivity' হলো সেই পেজ যেখানে লাইভ খেলা দেখাবে
                // আপনার দ্বিতীয় পেজের নাম যদি ভিন্ন হয়, তবে সেটি এখানে লিখবেন
                Intent intent = new Intent(MainActivity.this, VideoPlayerActivity.class);
                startActivity(intent);
            }
        });




    }



}