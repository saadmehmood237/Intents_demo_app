package com.android.intentsapp;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        getWindow().setStatusBarColor(ContextCompat.getColor(this, R.color.background));


        findViewById(R.id.card_call).setOnClickListener(v ->
                openDetail(getString(R.string.title_call), "CALL"));

        findViewById(R.id.card_sms).setOnClickListener(v ->
                openDetail(getString(R.string.title_sms), "SMS"));

        findViewById(R.id.card_email).setOnClickListener(v ->
                openDetail(getString(R.string.title_email), "EMAIL"));

        findViewById(R.id.card_camera).setOnClickListener(v ->
                openDetail(getString(R.string.title_camera), "CAMERA"));

        findViewById(R.id.card_gallery).setOnClickListener(v ->
                openDetail(getString(R.string.title_gallery), "GALLERY"));

        findViewById(R.id.card_share).setOnClickListener(v ->
                openDetail(getString(R.string.title_share), "SHARE"));

        findViewById(R.id.card_website).setOnClickListener(v ->
                openDetail(getString(R.string.title_website), "WEBSITE"));

        findViewById(R.id.card_map).setOnClickListener(v ->
                openDetail(getString(R.string.title_map), "MAP"));
    }

    private void openDetail(String title, String type) {
        Intent intent = new Intent(this, IntentDetailActivity.class);
        intent.putExtra("title", title);
        intent.putExtra("type", type);
        startActivity(intent);
    }
}
